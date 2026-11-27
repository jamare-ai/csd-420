package com.mycompany.module7circles;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {

        Pane pane = new Pane();

        Circle c1 = new Circle(75, 75, 40);
        c1.setStyle("-fx-fill: white; -fx-stroke: black;");

        Circle c2 = new Circle(225, 75, 40);
        c2.setStyle("-fx-fill: white; -fx-stroke: black;");

        Circle c3 = new Circle(75, 200, 40);
        c3.setStyle("-fx-fill: white; -fx-stroke: black;");

        Circle c4 = new Circle(225, 200, 40);
        c4.setStyle("-fx-fill: red; -fx-stroke: green;");

        pane.getChildren().addAll(c1, c2, c3, c4);

        Scene scene = new Scene(pane, 300, 275);

        primaryStage.setTitle("Module 7 Programming Assignment");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}