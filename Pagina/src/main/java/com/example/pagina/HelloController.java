package com.example.pagina;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label lblabel;

    @FXML
    protected void onHoleButtonClick() {
        lblabel.setText("");
    }
}
