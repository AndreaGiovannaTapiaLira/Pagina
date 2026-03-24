module com.example.pagina {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.pagina to javafx.fxml;
    exports com.example.pagina;
}