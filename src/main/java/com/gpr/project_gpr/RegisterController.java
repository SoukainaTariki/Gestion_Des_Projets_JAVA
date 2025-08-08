package com.gpr.project_gpr;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ResourceBundle;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.charset.StandardCharsets;


public class RegisterController {
    @FXML
    private TextField EmailFIeld;

    @FXML
    private TextField FirstnameTextField;

    @FXML
    private Button cancelButton;

    @FXML
    private TextField lastnameTextField;

    @FXML
    private Button registerbutton;

    @FXML
    private Label registrationMessageLabel;

    @FXML
    private TextField setPasswordField;

    @FXML
    private TextField usernameTextField;
    @FXML
    private Label registerlabelid;

    public Stage registerStage1;
    public void registerbuttonaction(ActionEvent event) throws IOException {
        if (usernameTextField.getText().isBlank() == false && setPasswordField.getText().isBlank() == false
                &&EmailFIeld.getText().isBlank() == false && FirstnameTextField.getText().isBlank() == false&&lastnameTextField.getText().isBlank() == false) {
            registerUser();
            Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
            registerStage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            registerStage1.setScene(new Scene(root));
            registerStage1.show();}
        else{registerlabelid.setText("Fill The Blanks");}}


    public void  cancelButtonAction(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("login.fxml"));
        registerStage1 = (Stage) ((Node) event.getSource()).getScene().getWindow();
        registerStage1.setScene(new Scene(root));
        registerStage1.show();}

    public void registerUser(){
        DatabaseConnection connectNow = new DatabaseConnection();
        try (Connection connectDB = connectNow.getConnection()) {
            if (connectDB == null) {
                System.out.println("Connection unavailable");
                return;
            }
            String sql = "INSERT INTO users(Name, Surname, username,MDP,Email) VALUES (?,?,?,?,?)";
            try (java.sql.PreparedStatement ps = connectDB.prepareStatement(sql)) {
                String firstname = FirstnameTextField.getText();
                String lastname = lastnameTextField.getText();
                String username = usernameTextField.getText();
                String password = setPasswordField.getText();
                String email = EmailFIeld.getText();
                String hashedPassword = hashPassword(password);

                ps.setString(1, firstname);
                ps.setString(2, lastname);
                ps.setString(3, username);
                ps.setString(4, hashedPassword);
                ps.setString(5, email);
                ps.executeUpdate();
            }
        }
        catch (SQLException e) {
            System.out.println(e);
        }
    }

    private String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(password.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return password;
        }
    }



}