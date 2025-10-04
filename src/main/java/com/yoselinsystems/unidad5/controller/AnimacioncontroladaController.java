
package com.yoselinsystems.unidad5.controller;

import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class AnimacioncontroladaController {

    @FXML
    private Pane subSceneContainer;

    private Group root3D;
    private Box cube;
    private SubScene subScene3D;
    private final double movimiento = 50;

    @FXML
    public void initialize() {

        cube = new Box(100, 100, 100);
        PhongMaterial material = new PhongMaterial(Color.DODGERBLUE);
        cube.setMaterial(material);


        cube.setTranslateX(0);
        cube.setTranslateY(50);
        cube.setTranslateZ(0);


        root3D = new Group(cube);


        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-600);
        camera.setTranslateY(0);  // cámara nivelada
        camera.setFarClip(1000);
        camera.setNearClip(0.1);
        camera.setFieldOfView(35);
        camera.getTransforms().add(new Rotate(-20, Rotate.X_AXIS)); // inclinación cámara


        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(200);
        light.setTranslateY(-100);
        light.setTranslateZ(-300);

        AmbientLight ambient = new AmbientLight(Color.rgb(100, 100, 100));
        root3D.getChildren().addAll(light, ambient);


        subScene3D = new SubScene(root3D, subSceneContainer.getPrefWidth(), subSceneContainer.getPrefHeight(), true, SceneAntialiasing.BALANCED);
        subScene3D.setFill(Color.LIGHTGRAY);
        subScene3D.setCamera(camera);

        subSceneContainer.getChildren().add(subScene3D);
    }

    @FXML
    private void moverIzquierda() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(300), cube);
        transition.setByX(-movimiento);
        transition.play();
    }

    @FXML
    private void moverDerecha() {
        TranslateTransition transition = new TranslateTransition(Duration.millis(300), cube);
        transition.setByX(movimiento);
        transition.play();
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
