package com.yoselinsystems.unidad5.controller;

import javafx.animation.AnimationTimer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CrowdsController {

    @FXML
    private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;
    private List<Sphere> crowd;
    private AnimationTimer animationTimer;

    private final int NUM_SPHERES = 200;  // Más esferas para un efecto de crowd más notorio
    private final Random random = new Random();
    private final double MAX_SPEED = 1.5;

    private final List<double[]> velocities = new ArrayList<>();

    @FXML
    private void initialize() {
        paneVisual.getChildren().clear();
        crowd = new ArrayList<>();
        root3D = new Group();

        for (int i = 0; i < NUM_SPHERES; i++) {
            Sphere s = new Sphere(4);


            s.setTranslateX(paneVisual.getWidth() / 2 + (random.nextDouble() - 0.5) * 200);
            s.setTranslateY(paneVisual.getHeight() / 2 + (random.nextDouble() - 0.5) * 200);
            s.setTranslateZ(-300 + (random.nextDouble() - 0.5) * 200);

            PhongMaterial material = new PhongMaterial(
                    Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble()));
            s.setMaterial(material);

            crowd.add(s);
            root3D.getChildren().add(s);

            double[] velocity = {
                    (random.nextDouble() - 0.5) * MAX_SPEED,
                    (random.nextDouble() - 0.5) * MAX_SPEED,
                    (random.nextDouble() - 0.5) * MAX_SPEED
            };
            velocities.add(velocity);
        }

        camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-600);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.BLACK);
        paneVisual.getChildren().add(subScene);


        paneVisual.widthProperty().addListener((obs, oldVal, newVal) -> subScene.setWidth(newVal.doubleValue()));
        paneVisual.heightProperty().addListener((obs, oldVal, newVal) -> subScene.setHeight(newVal.doubleValue()));

        animationTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateCrowd();
            }
        };
        animationTimer.start();
    }

    private void updateCrowd() {
        for (int i = 0; i < crowd.size(); i++) {
            Sphere s = crowd.get(i);
            double[] v = velocities.get(i);

            double newX = s.getTranslateX() + v[0];
            double newY = s.getTranslateY() + v[1];
            double newZ = s.getTranslateZ() + v[2];


            if (newX < 0 || newX > paneVisual.getWidth()) v[0] *= -1;
            if (newY < 0 || newY > paneVisual.getHeight()) v[1] *= -1;
            if (newZ < -800 || newZ > -50) v[2] *= -1;

            s.setTranslateX(newX);
            s.setTranslateY(newY);
            s.setTranslateZ(newZ);
        }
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
