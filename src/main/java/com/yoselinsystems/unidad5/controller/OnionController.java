package com.yoselinsystems.unidad5.controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class OnionController {

    @FXML private Canvas canvas;

    private List<List<Shape>> frames = new ArrayList<>();
    private int currentFrame = 0;

    private static class Shape {
        double x, y, radius;

        Shape(double x, double y, double radius) {
            this.x = x;
            this.y = y;
            this.radius = radius;
        }

        void draw(GraphicsContext gc, Color color, double opacity) {
            gc.setFill(color.deriveColor(0, 1, 1, opacity));
            gc.fillOval(x, y, radius, radius);
        }
    }

    @FXML
    public void initialize() {

        for (int i = 0; i < 5; i++) {
            List<Shape> frame = new ArrayList<>();
            frame.add(new Shape(100 + i * 20, 200, 30)); // Círculo moviéndose
            frames.add(frame);
        }
        drawFrame();
    }

    private void drawFrame() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());


        if (currentFrame > 0) {
            for (Shape s : frames.get(currentFrame - 1)) {
                s.draw(gc, Color.GRAY, 0.3);
            }
        }


        for (Shape s : frames.get(currentFrame)) {
            s.draw(gc, Color.BLUE, 1.0);
        }
    }

    @FXML
    private void handleNextFrame() {
        if (currentFrame < frames.size() - 1) {
            currentFrame++;
            drawFrame();
        }
    }

    @FXML
    private void handlePrevFrame() {
        if (currentFrame > 0) {
            currentFrame--;
            drawFrame();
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
