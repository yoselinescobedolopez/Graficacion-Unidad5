package com.yoselinsystems.unidad5.controller;


import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Path;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.CubicCurveTo;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class MorphingController {

    @FXML
    private StackPane root;

    private Path morphShape;

    @FXML
    public void initialize() {
        morphShape = createInitialShape();
        morphShape.setFill(Color.CORNFLOWERBLUE);
        root.getChildren().add(morphShape);
    }

    public void startMorphing() {
        Timeline timeline = new Timeline();


        CubicCurveTo side1 = (CubicCurveTo) morphShape.getElements().get(1);
        CubicCurveTo side2 = (CubicCurveTo) morphShape.getElements().get(2);
        CubicCurveTo side3 = (CubicCurveTo) morphShape.getElements().get(3);
        CubicCurveTo side4 = (CubicCurveTo) morphShape.getElements().get(4); // antes era invisible


        KeyFrame kf = new KeyFrame(Duration.seconds(2),


                new KeyValue(side1.controlX1Property(), 50),
                new KeyValue(side1.controlY1Property(), -100),
                new KeyValue(side1.controlX2Property(), 150),
                new KeyValue(side1.controlY2Property(), -100),
                new KeyValue(side1.xProperty(), 150),
                new KeyValue(side1.yProperty(), -100),


                new KeyValue(side2.controlX1Property(), 150),
                new KeyValue(side2.controlY1Property(), -50),
                new KeyValue(side2.controlX2Property(), 150),
                new KeyValue(side2.controlY2Property(), 50),
                new KeyValue(side2.xProperty(), 150),
                new KeyValue(side2.yProperty(), 100),


                new KeyValue(side3.controlX1Property(), 50),
                new KeyValue(side3.controlY1Property(), 100),
                new KeyValue(side3.controlX2Property(), -50),
                new KeyValue(side3.controlY2Property(), 100),
                new KeyValue(side3.xProperty(), -150),
                new KeyValue(side3.yProperty(), 100),


                new KeyValue(side4.controlX1Property(), -150),
                new KeyValue(side4.controlY1Property(), 50),
                new KeyValue(side4.controlX2Property(), -150),
                new KeyValue(side4.controlY2Property(), -50),
                new KeyValue(side4.xProperty(), -150),
                new KeyValue(side4.yProperty(), -100)
        );

        timeline.getKeyFrames().add(kf);
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.setAutoReverse(true);
        timeline.play();
    }


    private Path createInitialShape() {
        Path path = new Path();


        MoveTo moveTo = new MoveTo(0, -100); // Punto superior
        CubicCurveTo side1 = new CubicCurveTo(50, -100, 100, 50, 100, 50); // lado derecho
        CubicCurveTo side2 = new CubicCurveTo(100, 50, -100, 50, -100, 50); // base
        CubicCurveTo side3 = new CubicCurveTo(-100, 50, 0, -100, 0, -100); // lado izquierdo
        CubicCurveTo fakeSide = new CubicCurveTo(0, -100, 0, -100, 0, -100); // lado invisible

        path.getElements().addAll(moveTo, side1, side2, side3, fakeSide);
        path.setFill(Color.CORNFLOWERBLUE);


        path.setTranslateX(300); // mitad de 600
        path.setTranslateY(200); // mitad de 400

        return path;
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
