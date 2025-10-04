package com.yoselinsystems.unidad5.controller;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class InterpolatedController {

    @FXML
    private Circle headCircle;

    @FXML
    private Circle brazoCirculo;

    public void initialize() {
        Timeline timeline = new Timeline();


        KeyFrame kf1 = new KeyFrame(Duration.seconds(0),
                new KeyValue(brazoCirculo.translateXProperty(), 0),
                new KeyValue(brazoCirculo.translateYProperty(), 0));


        KeyFrame kf2 = new KeyFrame(Duration.seconds(1),
                new KeyValue(brazoCirculo.translateXProperty(), 30),
                new KeyValue(brazoCirculo.translateYProperty(), -60));


        KeyFrame kf3 = new KeyFrame(Duration.seconds(2),
                new KeyValue(brazoCirculo.translateXProperty(), 0),
                new KeyValue(brazoCirculo.translateYProperty(), 0));

        timeline.getKeyFrames().addAll(kf1, kf2, kf3);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.setAutoReverse(true);
        timeline.play();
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
