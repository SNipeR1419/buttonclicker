package com.example.clickycounter;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {
    @FXML
    private Label welcomeText;
    private int num =0;


    @FXML
    protected void onHelloButtonClick() {
      num++;
        welcomeText.setText(String.valueOf(num));

    }
}
