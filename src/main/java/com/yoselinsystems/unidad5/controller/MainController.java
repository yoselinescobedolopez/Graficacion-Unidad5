package com.yoselinsystems.unidad5.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class MainController {
    @FXML
    private AnchorPane contenidoPrincipal;

    private void cargarVista(String rutaFXML) {
        try {
            Node vista = FXMLLoader.load(getClass().getResource(rutaFXML));
            contenidoPrincipal.getChildren().setAll(vista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void onTweening(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/tweening-view.fxml");
    }
    public void onMorphing(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/morphing-view.fxml");
    }
    public void onSkinning(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/onion-view.fxml");
    }
    public void onInterpolated(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/interpolated-view.fxml");
    }
    public void onCel (ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/cel-view.fxml");
    }
    public void onMorph (ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/morph-view.fxml");
    }
    public void onSkeletal (ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/skeletal-view.fxml");
    }
    public void onMotion(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/motion-view.fxml");
    }
    public void onCrowds(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/crowds-view.fxml");
    }
    public void onAnimacion(ActionEvent actionEvent) {
        cargarVista("/com/yoselinsystems/unidad5/animacioncontrolada-view.fxml");
    }
}
