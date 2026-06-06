package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField txtNumber;

    @FXML
    private TextField txtNumber1;

    @FXML
    private TextField txtNumber2;

    @FXML
    private Label value;

    @FXML
    void onCalculateClick(ActionEvent event) {
        try {
            double a = Double.parseDouble(txtNumber.getText());
            double b = Double.parseDouble(txtNumber1.getText());
            double c = Double.parseDouble(txtNumber2.getText());

            double s = (a + b + c) / 2.0;
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

            value.setText(String.format("%.2f", area));

        } catch (Exception e) {
            value.setText("Гурвалжин оршихгүй");
        }
    }
}