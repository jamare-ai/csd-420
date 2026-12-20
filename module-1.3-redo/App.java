package com.mycompany.module1_3_assignmentcards;

/*
 * Name: Jamare McCallum
 * Course: CSD420 Advanced Java Programming
 * Assignment: Module 1.3
 *
 * This program displays four random playing cards
 * from a deck of 52 cards.
 *
 * The Refresh Cards button displays four new cards.
 * A Lambda Expression is used for the button.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Collections;

public class App extends Application {

    private final HBox cardBox = new HBox(10);

    private ArrayList<Integer> previousCards =
            new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {

        // Set up the card display
        cardBox.setAlignment(Pos.CENTER);

        // Create the refresh button
        Button refreshButton =
                new Button("Refresh Cards");

        // Lambda Expression
        refreshButton.setOnAction(e -> displayCards());

        // Create the main layout
        VBox root = new VBox(20);

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        root.getChildren().addAll(
                cardBox, refreshButton
        );

        // Display four cards when the program starts
        displayCards();

        // Create the scene
        Scene scene = new Scene(root, 550, 250);

        // Set up the window
        primaryStage.setTitle(
                "Module 1.3 - Random Playing Cards"
        );

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // Method to display four random cards
    private void displayCards() {

        ArrayList<Integer> deck = new ArrayList<>();

        // Create a deck of 52 cards
        for (int i = 1; i <= 52; i++) {
            deck.add(i);
        }

        // Shuffle the cards
        Collections.shuffle(deck);

        ArrayList<Integer> selectedCards =
                new ArrayList<>();

        // Select four different cards
        for (int card : deck) {

            // Do not repeat cards from the last display
            if (!previousCards.contains(card)) {
                selectedCards.add(card);
            }

            if (selectedCards.size() == 4) {
                break;
            }
        }

        // Remove the old cards
        cardBox.getChildren().clear();

        // Display the four selected cards
        for (int card : selectedCards) {

            String imagePath =
                    "/cards/" + card + ".png";

            Image image = new Image(
                    getClass()
                    .getResource(imagePath)
                    .toExternalForm()
            );

            ImageView imageView = new ImageView(image);

            imageView.setFitWidth(100);
            imageView.setFitHeight(150);
            imageView.setPreserveRatio(true);

            cardBox.getChildren().add(imageView);
        }

        // Remember the cards currently displayed
        previousCards = selectedCards;
    }

    public static void main(String[] args) {
        launch(args);
    }
}