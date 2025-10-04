package com.yoselinsystems.unidad5.controller;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

import java.io.IOException;


public class MotionController {

    @FXML private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;

    private Sphere[] joints;
    private Cylinder[] bones;

    private AnimationTimer animationTimer;

    private static final int JOINT_COUNT = 15;
    private static final double JOINT_RADIUS = 5;
    private static final double BONE_RADIUS = 2;


    private static final double[][] basePositions = {
            {0, 110, 0},     // 0 Cabeza
            {0, 70, 0},      // 1 Cuello/Tórax superior
            {0, 30, 0},      // 2 Tórax inferior
            {-20, 70, 0},    // 3 Hombro izquierdo
            {-40, 45, 10},   // 4 Codo izquierdo
            {-50, 10, 20},   // 5 Muñeca izquierda
            {20, 70, 0},     // 6 Hombro derecho
            {40, 45, -10},   // 7 Codo derecho
            {50, 10, -20},   // 8 Muñeca derecho
            {-15, -20, 0},   // 9 Cadera izquierda
            {-15, -70, 0},   // 10 Rodilla izquierda
            {-10, -110, 10}, // 11 Tobillo izquierdo
            {15, -20, 0},    // 12 Cadera derecha
            {15, -70, 0},    // 13 Rodilla derecha
            {10, -110, -10}  // 14 Tobillo derecho
    };

    @FXML
    private void onIniciar() {
        paneVisual.getChildren().clear();

        root3D = new Group();

        joints = new Sphere[JOINT_COUNT];
        bones = new Cylinder[JOINT_COUNT - 1];

        PhongMaterial jointMaterial = new PhongMaterial(Color.GREENYELLOW);
        PhongMaterial boneMaterial = new PhongMaterial(Color.DARKGREEN);


        for (int i = 0; i < JOINT_COUNT; i++) {
            joints[i] = new Sphere(JOINT_RADIUS);
            joints[i].setMaterial(jointMaterial);
            joints[i].setTranslateX(basePositions[i][0]);
            joints[i].setTranslateY(basePositions[i][1]);
            joints[i].setTranslateZ(basePositions[i][2]);
            root3D.getChildren().add(joints[i]);
        }


        int[][] connections = {
                {0,1},{1,2},{1,3},{3,4},{4,5},
                {1,6},{6,7},{7,8},{2,9},{9,10},
                {10,11},{2,12},{12,13},{13,14}
        };

        for (int i = 0; i < connections.length; i++) {
            bones[i] = new Cylinder(BONE_RADIUS, 10);
            bones[i].setMaterial(boneMaterial);
            root3D.getChildren().add(bones[i]);
        }


        camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-400);
        camera.setNearClip(0.1);
        camera.setFarClip(2000);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.BLACK);

        Group wrapper = new Group(root3D);
        wrapper.setTranslateX(subScene.getWidth() / 8);
        wrapper.setTranslateY(subScene.getHeight() / 8);
        wrapper.setScaleX(1.8);
        wrapper.setScaleY(1.8);
        wrapper.setScaleZ(1.8);


        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateZ(-200);
        wrapper.getChildren().add(light);

        paneVisual.getChildren().add(new Group(subScene));
        subScene.setRoot(wrapper);

        animationTimer = new AnimationTimer() {
            private long previousTime = 0;
            private double animationPos = 0;

            @Override
            public void handle(long now) {
                if (previousTime == 0) {
                    previousTime = now;
                    return;
                }

                double deltaSeconds = (now - previousTime) / 1_000_000_000.0;

                animationPos += deltaSeconds;


                for (int i = 0; i < JOINT_COUNT; i++) {
                    double x = basePositions[i][0] + 10 * Math.sin(animationPos + i);
                    double y = basePositions[i][1] + 5 * Math.cos(animationPos + i * 1.1);
                    double z = basePositions[i][2] + 10 * Math.sin(animationPos + i * 1.7);

                    joints[i].setTranslateX(x);
                    joints[i].setTranslateY(y);
                    joints[i].setTranslateZ(z);
                }


                for (int i = 0; i < connections.length; i++) {
                    updateBone(bones[i], joints[connections[i][0]], joints[connections[i][1]]);
                }

                previousTime = now;
            }
        };

        animationTimer.start();
    }


    private void updateBone(Cylinder bone, Sphere startJoint, Sphere endJoint) {
        double x1 = startJoint.getTranslateX();
        double y1 = startJoint.getTranslateY();
        double z1 = startJoint.getTranslateZ();

        double x2 = endJoint.getTranslateX();
        double y2 = endJoint.getTranslateY();
        double z2 = endJoint.getTranslateZ();

        double dx = x2 - x1;
        double dy = y2 - y1;
        double dz = z2 - z1;

        double length = Math.sqrt(dx*dx + dy*dy + dz*dz);
        bone.setHeight(length);

        bone.setTranslateX((x1+x2)/2);
        bone.setTranslateY((y1+y2)/2);
        bone.setTranslateZ((z1+z2)/2);

        double angleZ = Math.toDegrees(Math.atan2(dy, dx));
        double angleX = Math.toDegrees(Math.acos(dz / length));

        bone.getTransforms().clear();
        bone.getTransforms().addAll(new Rotate(-angleZ, Rotate.Z_AXIS), new Rotate(angleX, Rotate.X_AXIS));
    }

    @FXML
    private void onDetener() {
        if (animationTimer != null)
            animationTimer.stop();
    }

    @FXML
    public void onRegresar(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainController.class.getResource("/com/yoselinsystems/unidad5/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);


        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();


        currentStage.setScene(scene);
        currentStage.setTitle("Menú");
        currentStage.show();
    }
}