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

public class TweeningController {

    @FXML
    private Circle animatedCircle;

    public void initialize() {
        applyTweening();
    }

    private void applyTweening() {

        Timeline timeline = new Timeline();

        KeyValue kv = new KeyValue(animatedCircle.translateXProperty(), 300); // movimiento de 0 a 300 px
        KeyFrame kf = new KeyFrame(Duration.seconds(2), kv);

        timeline.getKeyFrames().add(kf);
        timeline.setAutoReverse(true);
        timeline.setCycleCount(Timeline.INDEFINITE);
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
