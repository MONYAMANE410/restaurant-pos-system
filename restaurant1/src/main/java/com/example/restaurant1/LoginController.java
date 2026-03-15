package com.example.restaurant1;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.*;
import java.util.Scanner;

public class LoginController {

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPass;

    // LOGIN
    @FXML
    private void login(){

        String username = txtUser.getText();
        String password = txtPass.getText();

        try{

            File file = new File("users.txt");

            if(!file.exists()){
                file.createNewFile();
            }

            Scanner scanner = new Scanner(file);

            while(scanner.hasNextLine()){

                String line = scanner.nextLine();
                String[] userData = line.split(",");

                if(userData[0].equals(username) && userData[1].equals(password)){

                    openMenu();
                    return;

                }
            }

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Invalid Username or Password");
            alert.show();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // REGISTER
    @FXML
    private void register(){

        String username = txtUser.getText();
        String password = txtPass.getText();

        if(username.isEmpty() || password.isEmpty()){

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("Enter Username and Password");
            alert.show();
            return;
        }

        try{

            FileWriter writer = new FileWriter("users.txt", true);

            writer.write(username + "," + password + "\n");

            writer.close();

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("User Registered Successfully!");
            alert.show();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // OPEN MENU
    private void openMenu(){

        try{

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/restaurant1/menu.fxml"));
            Scene scene = new Scene(loader.load());

            Stage stage = (Stage) txtUser.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Restaurant POS");

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}