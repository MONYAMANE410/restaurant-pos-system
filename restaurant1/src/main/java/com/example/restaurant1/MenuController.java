package com.example.restaurant1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Map;

public class MenuController {

    // Dinner
    @FXML private CheckBox chkBeefRice;
    @FXML private CheckBox chkChickenRice;
    @FXML private CheckBox chkPapBeef;

    // Dessert
    @FXML private RadioButton rbCake;
    @FXML private RadioButton rbIceCream;
    @FXML private RadioButton rbFruit;

    // Payment
    @FXML private RadioButton rbCash;
    @FXML private RadioButton rbMpesa;
    @FXML private RadioButton rbEcocash;
    @FXML private RadioButton rbCard;

    // Fields
    @FXML private TextField txtTendered;
    @FXML private TextField txtChange;
    @FXML private Label lblTotal;
    @FXML private Label lblCashier;
    @FXML private TextArea txtReceipt;

    // Drink quantities
    private Map<String,Integer> drinks = new HashMap<>();

    private int total = 0;

    private static int orderNumber = 1000;

    // Prices
    private final int PRICE_BEEF_RICE = 75;
    private final int PRICE_CHICKEN_RICE = 70;
    private final int PRICE_PAP_BEEF = 65;

    private final int PRICE_CAKE = 40;
    private final int PRICE_ICE = 30;
    private final int PRICE_FRUIT = 25;

    private final int PRICE_COKE = 15;
    private final int PRICE_FANTA = 15;
    private final int PRICE_SPRITE = 15;
    private final int PRICE_WATER = 10;
    private final int PRICE_JUICE = 18;
    private final int PRICE_WINE = 40;

    // ------------------------------------------------
    // INITIALIZE
    // ------------------------------------------------

    @FXML
    public void initialize(){

        chkBeefRice.setOnAction(e -> updateReceipt());
        chkChickenRice.setOnAction(e -> updateReceipt());
        chkPapBeef.setOnAction(e -> updateReceipt());

        rbCake.setOnAction(e -> updateReceipt());
        rbIceCream.setOnAction(e -> updateReceipt());
        rbFruit.setOnAction(e -> updateReceipt());
    }

    // ------------------------------------------------
    // DRINK BUTTONS
    // ------------------------------------------------

    @FXML private void addCoke(ActionEvent e){ addDrink("Coke"); }
    @FXML private void addFanta(ActionEvent e){ addDrink("Fanta"); }
    @FXML private void addSprite(ActionEvent e){ addDrink("Sprite"); }
    @FXML private void addWater(ActionEvent e){ addDrink("Water"); }
    @FXML private void addJuice(ActionEvent e){ addDrink("Orange Juice"); }
    @FXML private void addWine(ActionEvent e){ addDrink("Wine"); }

    private void addDrink(String drink){

        drinks.put(drink, drinks.getOrDefault(drink,0)+1);

        updateReceipt();
    }

    // ------------------------------------------------
    // CALCULATE TOTAL
    // ------------------------------------------------

    private void calculateTotal(){

        total = 0;

        if(chkBeefRice.isSelected()) total += PRICE_BEEF_RICE;
        if(chkChickenRice.isSelected()) total += PRICE_CHICKEN_RICE;
        if(chkPapBeef.isSelected()) total += PRICE_PAP_BEEF;

        if(rbCake.isSelected()) total += PRICE_CAKE;
        if(rbIceCream.isSelected()) total += PRICE_ICE;
        if(rbFruit.isSelected()) total += PRICE_FRUIT;

        for(Map.Entry<String,Integer> entry : drinks.entrySet()){

            String drink = entry.getKey();
            int qty = entry.getValue();

            int price = 0;

            switch(drink){
                case "Coke": price = PRICE_COKE; break;
                case "Fanta": price = PRICE_FANTA; break;
                case "Sprite": price = PRICE_SPRITE; break;
                case "Water": price = PRICE_WATER; break;
                case "Orange Juice": price = PRICE_JUICE; break;
                case "Wine": price = PRICE_WINE; break;
            }

            total += price * qty;
        }

        lblTotal.setText("R" + total);
    }

    // ------------------------------------------------
    // UPDATE RECEIPT PREVIEW
    // ------------------------------------------------

    private void updateReceipt(){

        calculateTotal();

        StringBuilder receipt = new StringBuilder();

        receipt.append("--------------------------------\n");
        receipt.append("        KASI RESTAURANT\n");
        receipt.append("--------------------------------\n");

        receipt.append("Order #: ").append(orderNumber).append("\n\n");

        receipt.append("Cashier: ").append(lblCashier.getText()).append("\n");

        receipt.append("Date: ").append(LocalDate.now()).append("\n");
        receipt.append("Time: ").append(LocalTime.now().withNano(0)).append("\n\n");

        if(chkBeefRice.isSelected())
            receipt.append("Rice + Beef        R75\n");

        if(chkChickenRice.isSelected())
            receipt.append("Rice + Chicken     R70\n");

        if(chkPapBeef.isSelected())
            receipt.append("Pap + Beef         R65\n");

        if(rbCake.isSelected())
            receipt.append("Chocolate Cake     R40\n");

        if(rbIceCream.isSelected())
            receipt.append("Ice Cream          R30\n");

        if(rbFruit.isSelected())
            receipt.append("Fruit Salad        R25\n");

        for(Map.Entry<String,Integer> entry : drinks.entrySet()){

            String drink = entry.getKey();
            int qty = entry.getValue();

            int price = 0;

            switch(drink){
                case "Coke": price = PRICE_COKE; break;
                case "Fanta": price = PRICE_FANTA; break;
                case "Sprite": price = PRICE_SPRITE; break;
                case "Water": price = PRICE_WATER; break;
                case "Orange Juice": price = PRICE_JUICE; break;
                case "Wine": price = PRICE_WINE; break;
            }

            receipt.append(drink)
                    .append(" x").append(qty)
                    .append("        R")
                    .append(price * qty)
                    .append("\n");
        }

        receipt.append("\nTOTAL:             R").append(total).append("\n");

        txtReceipt.setText(receipt.toString());
    }

    // ------------------------------------------------
    // CALCULATE CHANGE
    // ------------------------------------------------

    @FXML
    private void calculateChange(){

        try{

            int tendered = Integer.parseInt(txtTendered.getText());

            if(tendered < total){

                showAlert("Tendered amount is less than total!");
                txtChange.clear();
                return;
            }

            int change = tendered - total;

            txtChange.setText("R" + change);

        }
        catch(Exception e){

            showAlert("Enter valid amount");
        }
    }

    // ------------------------------------------------
    // PURCHASE ORDER
    // ------------------------------------------------

    @FXML
    private void purchaseOrder(){

        try{

            int tendered = Integer.parseInt(txtTendered.getText());

            if(tendered < total){

                showAlert("Tendered amount is less than total!");
                return;
            }

            int change = tendered - total;

            txtChange.setText("R" + change);

            String payment = "";

            if(rbCash.isSelected()) payment="Cash";
            if(rbMpesa.isSelected()) payment="Mpesa";
            if(rbEcocash.isSelected()) payment="Ecocash";
            if(rbCard.isSelected()) payment="Card";

            String finalReceipt = txtReceipt.getText()
                    + "Tendered:          R" + tendered + "\n"
                    + "Change:            R" + change + "\n\n"
                    + "Payment: " + payment + "\n"
                    + "\nThank you for purchasing\nat KASI Restaurant!\n"
                    + "--------------------------------\n\n";

            txtReceipt.setText(finalReceipt);

            saveTransaction(finalReceipt);

            openReceiptWindow(finalReceipt);

            orderNumber++;

        }
        catch(Exception e){

            showAlert("Enter valid tendered amount");
        }
    }

    // ------------------------------------------------
    // OPEN RECEIPT WINDOW
    // ------------------------------------------------

    private void openReceiptWindow(String receiptText){

        try{

            FXMLLoader loader = new FXMLLoader(getClass().getResource("receipt.fxml"));

            Parent root = loader.load();

            ReceiptController controller = loader.getController();

            controller.setReceiptText(receiptText);

            Stage stage = new Stage();

            stage.setTitle("Receipt");

            stage.setScene(new Scene(root));

            stage.show();

        }
        catch(Exception e){

            e.printStackTrace();
        }
    }

    // ------------------------------------------------
    // SAVE TRANSACTION
    // ------------------------------------------------

    private void saveTransaction(String receipt){

        try{

            FileWriter writer = new FileWriter("transactions.txt", true);

            writer.write(receipt);

            writer.close();

        }
        catch(IOException e){

            showAlert("Error saving transaction");
        }
    }

    // ------------------------------------------------
    // RESET ORDER
    // ------------------------------------------------

    @FXML
    private void resetOrder(){

        chkBeefRice.setSelected(false);
        chkChickenRice.setSelected(false);
        chkPapBeef.setSelected(false);

        rbCake.setSelected(false);
        rbIceCream.setSelected(false);
        rbFruit.setSelected(false);

        rbCash.setSelected(false);
        rbMpesa.setSelected(false);
        rbEcocash.setSelected(false);
        rbCard.setSelected(false);

        drinks.clear();

        txtTendered.clear();
        txtChange.clear();
        txtReceipt.clear();

        lblTotal.setText("R0");

        total = 0;
    }

    // ------------------------------------------------
    // EXIT
    // ------------------------------------------------

    @FXML
    private void exitSystem(){

        System.exit(0);
    }

    // ------------------------------------------------
    // ALERT
    // ------------------------------------------------

    private void showAlert(String msg){

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Error");

        alert.setContentText(msg);

        alert.showAndWait();
    }

    public void setCashier(String username) {
    }
}