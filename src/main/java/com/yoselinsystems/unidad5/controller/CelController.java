package com.yoselinsystems.unidad5.controller;

import javafx.animation.RotateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.PointLight;
import javafx.scene.AmbientLight;
import java.io.IOException;

public class CelController {

    @FXML
    private Group rootGroup;

    public void initialize() {
        double sceneWidth = 800;
        double sceneHeight = 600;

        // Crear cámara
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-500);
        camera.setNearClip(0.1);
        camera.setFarClip(1000.0);

        // Crear cubo
        Box box = new Box(100, 100, 100);
        box.setTranslateX(-150);
        box.setTranslateY(0);
        box.setTranslateZ(0);

        // Material del cubo
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(Color.DARKBLUE);
        material.setSpecularColor(Color.BLACK);
        box.setMaterial(material);

        // Rotación
        RotateTransition rotate = new RotateTransition(Duration.seconds(5), box);
        rotate.setAxis(Rotate.Y_AXIS);
        rotate.setFromAngle(0);
        rotate.setToAngle(360);
        rotate.setCycleCount(RotateTransition.INDEFINITE);
        rotate.play();

        // Luz direccional
        PointLight light = new PointLight(Color.WHITE);
        light.setTranslateX(-150);
        light.setTranslateY(-150);
        light.setTranslateZ(-200);

        // Luz ambiental
        AmbientLight ambient = new AmbientLight(Color.color(0.2, 0.2, 0.2));

        // Centrar el grupo en la pantalla
        rootGroup.setTranslateX(sceneWidth / 2);
        rootGroup.setTranslateY(sceneHeight / 2);

        // Añadir nodos al grupo raíz
        rootGroup.getChildren().addAll(box, light, ambient);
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
