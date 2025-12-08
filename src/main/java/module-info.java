module org.example.hms {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;

    opens org.example.hms to javafx.fxml;
    exports org.example.hms;
}