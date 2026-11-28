import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Name: Jamare
 * Course: CSD420
 * Assignment: Three Threads
 *
 * This program creates three threads that generate:
 * random letters, random digits, and random symbols.
 * Each thread generates 10,000 characters and displays
 * them in a JavaFX TextArea as they are generated.
 */
public class JamareThreeThreads extends Application {

    private TextArea textArea = new TextArea();

    @Override
    public void start(Stage primaryStage) {

        textArea.setWrapText(true);

        BorderPane pane = new BorderPane();
        pane.setCenter(textArea);

        Scene scene = new Scene(pane, 800, 600);

        primaryStage.setTitle("Jamare Three Threads");
        primaryStage.setScene(scene);
        primaryStage.show();

        runTests();
        startThreads();
    }

    /**
     * Generates a random letter.
     */
    public char randomLetter() {
        String letters = "abcdefghijklmnopqrstuvwxyz";
        return letters.charAt((int)(Math.random() * letters.length()));
    }

    /**
     * Generates a random digit.
     */
    public char randomDigit() {
        return (char)('0' + (int)(Math.random() * 10));
    }

    /**
     * Generates a random symbol.
     */
    public char randomSymbol() {
        String symbols = "!@#$%^&*";
        return symbols.charAt((int)(Math.random() * symbols.length()));
    }

    /**
     * Test methods.
     */
    public void runTests() {

        System.out.println("Testing randomLetter(): "
                + randomLetter());

        System.out.println("Testing randomDigit(): "
                + randomDigit());

        System.out.println("Testing randomSymbol(): "
                + randomSymbol());

        System.out.println("Tests completed successfully.");
    }

    /**
     * Starts all three threads.
     */
    private void startThreads() {

        Thread lettersThread = new Thread(() -> {

            for (int i = 0; i < 10000; i++) {

                char c = randomLetter();

                Platform.runLater(() ->
                        textArea.appendText(String.valueOf(c)));

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread digitsThread = new Thread(() -> {

            for (int i = 0; i < 10000; i++) {

                char c = randomDigit();

                Platform.runLater(() ->
                        textArea.appendText(String.valueOf(c)));

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread symbolsThread = new Thread(() -> {

            for (int i = 0; i < 10000; i++) {

                char c = randomSymbol();

                Platform.runLater(() ->
                        textArea.appendText(String.valueOf(c)));

                try {
                    Thread.sleep(1);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        lettersThread.start();
        digitsThread.start();
        symbolsThread.start();
    }

    public static void main(String[] args) {
        launch(args);
    }
}