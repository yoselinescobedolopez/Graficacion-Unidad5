
package com.yoselinsystems.unidad5.funciones;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;




public class AnimacioncontroladaApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AnimacioncontroladaApplication.class.getResource("animacioncontrolada-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("Animacion controlada por el usuario");
        stage.setScene(scene);
        stage.show();
    }
}