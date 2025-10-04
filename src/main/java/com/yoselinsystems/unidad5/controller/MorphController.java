package com.yoselinsystems.unidad5.controller;
import javafx.animation.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class MorphController {

    @FXML
    private Pane paneVisual;

    private Group root3D;
    private SubScene subScene;
    private PerspectiveCamera camera;
    private Sphere sphere;
    private Rotate rotateY;
    private Timeline morphTimeline;
    private AnimationTimer rotateTimer;

    @FXML
    private void onIniciar() {
        paneVisual.getChildren().clear();

        root3D = new Group();

        sphere = new Sphere(50);


        PhongMaterial material = new PhongMaterial(Color.TURQUOISE);
        sphere.setMaterial(material);

        root3D.getChildren().add(sphere);


        AmbientLight ambientLight = new AmbientLight(Color.WHITE);
        root3D.getChildren().add(ambientLight);


        PointLight pointLight = new PointLight(Color.WHITE);
        root3D.getChildren().add(pointLight);

        rotateY = new Rotate(0, Rotate.Y_AXIS);
        root3D.getTransforms().add(rotateY);

        camera = new PerspectiveCamera(true);
        camera.setNearClip(0.1);
        camera.setFarClip(1000.0);
        camera.setTranslateZ(-400);

        subScene = new SubScene(root3D, paneVisual.getWidth(), paneVisual.getHeight(), true, null);
        subScene.setCamera(camera);
        subScene.setFill(Color.LIGHTGRAY);

        paneVisual.getChildren().add(subScene);

        paneVisual.widthProperty().addListener((obs, oldVal, newVal) -> {
            subScene.setWidth(newVal.doubleValue());
            sphere.setTranslateX(newVal.doubleValue() / 2);
            pointLight.setTranslateX(newVal.doubleValue() / 2);
        });

        paneVisual.heightProperty().addListener((obs, oldVal, newVal) -> {
            subScene.setHeight(newVal.doubleValue());
            sphere.setTranslateY(newVal.doubleValue() / 2);
            pointLight.setTranslateY(newVal.doubleValue() / 2);
        });


        sphere.setTranslateX(paneVisual.getWidth() / 10);
        sphere.setTranslateY(paneVisual.getHeight() / 10);
        pointLight.setTranslateX(paneVisual.getWidth() / 10);
        pointLight.setTranslateY(paneVisual.getHeight() / 10);
        pointLight.setTranslateZ(-300);


        rotateTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                rotateY.setAngle((rotateY.getAngle() + 0.5) % 360);
            }
        };
        rotateTimer.start();


        KeyValue kvGrow = new KeyValue(sphere.radiusProperty(), 120, Interpolator.EASE_BOTH);
        KeyFrame kfGrow = new KeyFrame(Duration.seconds(2), kvGrow);
        KeyValue kvShrink = new KeyValue(sphere.radiusProperty(), 50, Interpolator.EASE_BOTH);
        KeyFrame kfShrink = new KeyFrame(Duration.seconds(4), kvShrink);

        morphTimeline = new Timeline(kfGrow, kfShrink);
        morphTimeline.setCycleCount(Animation.INDEFINITE);
        morphTimeline.setAutoReverse(true);
        morphTimeline.play();
    }

    @FXML
    private void onDetener() {
        if (morphTimeline != null) {
            morphTimeline.stop();
        }
        if (rotateTimer != null) {
            rotateTimer.stop();
        }
        paneVisual.getChildren().clear();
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