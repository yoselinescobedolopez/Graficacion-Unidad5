module com.yoselinsystems.unidad5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires javafx.base;

    opens com.yoselinsystems.unidad5 to javafx.fxml;
    exports com.yoselinsystems.unidad5;
    exports com.yoselinsystems.unidad5.controller;
    opens com.yoselinsystems.unidad5.controller to javafx.fxml;
}