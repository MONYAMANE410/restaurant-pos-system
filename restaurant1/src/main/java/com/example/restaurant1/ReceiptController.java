package com.example.restaurant1;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class ReceiptController {

    @FXML
    private TextArea txtReceiptDisplay;

    public void setReceiptText(String receiptText){

        txtReceiptDisplay.setText(receiptText);

    }

    @FXML
    private void closeWindow(){

        Stage stage = (Stage) txtReceiptDisplay.getScene().getWindow();
        stage.close();

    }
}