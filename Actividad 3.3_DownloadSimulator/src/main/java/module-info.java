module com.yazidsistems.app.downloadsimulator {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.yazidsistems.app.downloadsimulator to javafx.fxml;
    exports com.yazidsistems.app.downloadsimulator;
}