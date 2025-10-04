package com.yoselinsystems.unidad5.controller;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class SkeletalController implements Initializable {

    @FXML
    private Pane subSceneContainer;

    @FXML
    private Button btnRegresar;

    private final Group root3D = new Group();

    // Partes del esqueleto
    private final Box torso = new Box(80, 150, 40);
    private final Box head = new Box(50, 50, 50);

    private final Box leftUpperArm = new Box(20, 100, 20);
    private final Box leftLowerArm = new Box(15, 80, 15);
    private final Box rightUpperArm = new Box(20, 100, 20);
    private final Box rightLowerArm = new Box(15, 80, 15);

    private final Box leftUpperLeg = new Box(25, 120, 25);
    private final Box leftLowerLeg = new Box(20, 100, 20);
    private final Box rightUpperLeg = new Box(25, 120, 25);
    private final Box rightLowerLeg = new Box(20, 100, 20);

    // Rotaciones para animación solo brazos
    private final Rotate leftUpperArmRotate = new Rotate(0, Rotate.Z_AXIS);
    private final Rotate leftLowerArmRotate = new Rotate(0, Rotate.Z_AXIS);
    private final Rotate rightUpperArmRotate = new Rotate(0, Rotate.Z_AXIS);
    private final Rotate rightLowerArmRotate = new Rotate(0, Rotate.Z_AXIS);

    private double angle = 0;
    private boolean increasing = true;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setup3DScene();
        startAnimation();
    }

    private void setup3DScene() {
        if (subSceneContainer == null) return;

        PhongMaterial material = new PhongMaterial(Color.LIGHTBLUE);


        torso.setMaterial(material);
        head.setMaterial(material);

        leftUpperArm.setMaterial(material);
        leftLowerArm.setMaterial(material);
        rightUpperArm.setMaterial(material);
        rightLowerArm.setMaterial(material);

        leftUpperLeg.setMaterial(material);
        leftLowerLeg.setMaterial(material);
        rightUpperLeg.setMaterial(material);
        rightLowerLeg.setMaterial(material);


        torso.setTranslateY(0);
        head.setTranslateY(-125);


        leftUpperArm.setTranslateX(-60);
        leftUpperArm.setTranslateY(-50);
        leftUpperArm.getTransforms().add(leftUpperArmRotate);

        leftLowerArm.setTranslateY(50);
        leftLowerArm.getTransforms().add(leftLowerArmRotate);
        Group leftLowerArmGroup = new Group(leftLowerArm);
        leftLowerArmGroup.setTranslateY(100);

        Group leftUpperArmGroup = new Group(leftUpperArm, leftLowerArmGroup);


        rightUpperArm.setTranslateX(60);
        rightUpperArm.setTranslateY(-50);
        rightUpperArm.getTransforms().add(rightUpperArmRotate);

        rightLowerArm.setTranslateY(50);
        rightLowerArm.getTransforms().add(rightLowerArmRotate);
        Group rightLowerArmGroup = new Group(rightLowerArm);
        rightLowerArmGroup.setTranslateY(100);

        Group rightUpperArmGroup = new Group(rightUpperArm, rightLowerArmGroup);

        // Piernas Izquierdas
        leftUpperLeg.setTranslateX(-25);
        leftUpperLeg.setTranslateY(100);

        leftLowerLeg.setTranslateY(60);
        Group leftLowerLegGroup = new Group(leftLowerLeg);
        leftLowerLegGroup.setTranslateY(120);

        Group leftUpperLegGroup = new Group(leftUpperLeg, leftLowerLegGroup);

        // Piernas Derechas
        rightUpperLeg.setTranslateX(25);
        rightUpperLeg.setTranslateY(100);

        rightLowerLeg.setTranslateY(60);
        Group rightLowerLegGroup = new Group(rightLowerLeg);
        rightLowerLegGroup.setTranslateY(120);

        Group rightUpperLegGroup = new Group(rightUpperLeg, rightLowerLegGroup);


        Group torsoGroup = new Group(torso, head, leftUpperArmGroup, rightUpperArmGroup, leftUpperLegGroup, rightUpperLegGroup);

        root3D.getChildren().add(torsoGroup);


        Box ground = new Box(800, 5, 800);
        ground.setTranslateY(350);
        ground.setMaterial(new PhongMaterial(Color.DARKGRAY));
        root3D.getChildren().add(ground);


        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-1000);
        camera.setNearClip(0.1);
        camera.setFarClip(2000.0);
        camera.setFieldOfView(35);


        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(400);
        light.setTranslateY(-300);
        light.setTranslateZ(-500);

        AmbientLight ambient = new AmbientLight(Color.rgb(80, 80, 80));
        root3D.getChildren().addAll(light, ambient);


        SubScene subScene3D = new SubScene(
                root3D,
                subSceneContainer.getWidth(),
                subSceneContainer.getHeight(),
                true,
                SceneAntialiasing.BALANCED
        );

        subScene3D.setCamera(camera);
        subScene3D.setFill(Color.LIGHTGRAY);

        subScene3D.widthProperty().bind(subSceneContainer.widthProperty());
        subScene3D.heightProperty().bind(subSceneContainer.heightProperty());

        subSceneContainer.getChildren().add(subScene3D);
    }

    private void startAnimation() {
        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                animate();
            }
        };
        timer.start();
    }

    private void animate() {
        if (increasing) {
            angle += 1;
            if (angle > 45) increasing = false;
        } else {
            angle -= 1;
            if (angle < -45) increasing = true;
        }


        leftUpperArmRotate.setAngle(angle);
        leftLowerArmRotate.setAngle(-angle * 0.8);

        rightUpperArmRotate.setAngle(-angle);
        rightLowerArmRotate.setAngle(angle * 0.8);
    }

    @FXML
    public void onRegresar(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/yoselinsystems/unidad5/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);

        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        currentStage.setScene(scene);
        currentStage.setTitle("Menú");
        currentStage.show();
    }
}
