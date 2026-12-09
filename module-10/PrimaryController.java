package com.mycompany.mccallummod10javafx;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PrimaryController {

    @FXML
    private TextField idField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField favoriteTeamField;

    private final String URL = "jdbc:mysql://localhost:3307/databasedb";
    private final String USER = "student1";
    private final String PASSWORD = "pass";

    @FXML
    private void displayRecord() {

        try {
            Connection conn =
                DriverManager.getConnection(URL, USER, PASSWORD);

            String sql =
                "SELECT * FROM fans WHERE id = ?";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setInt(1,
                Integer.parseInt(idField.getText()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                firstNameField.setText(
                    rs.getString("firstname"));

                lastNameField.setText(
                    rs.getString("lastname"));

                favoriteTeamField.setText(
                    rs.getString("favoriteteam"));
            }

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void updateRecord() {

        try {

            Connection conn =
                DriverManager.getConnection(URL, USER, PASSWORD);

            String sql =
                "UPDATE fans SET firstname=?, lastname=?, favoriteteam=? WHERE id=?";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setString(1,
                firstNameField.getText());

            ps.setString(2,
                lastNameField.getText());

            ps.setString(3,
                favoriteTeamField.getText());

            ps.setInt(4,
                Integer.parseInt(idField.getText()));

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}