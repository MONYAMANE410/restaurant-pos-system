package com.example.restaurant1;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Transaction {
    private final StringProperty item;
    private final DoubleProperty price;

    public Transaction(String item, double price) {
        this.item = new SimpleStringProperty(item);
        this.price = new SimpleDoubleProperty(price);
    }

    // Getters
    public StringProperty itemProperty() { return item; }
    public DoubleProperty priceProperty() { return price; }
}
