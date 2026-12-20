module com.mycompany.module1_3_assignmentcards {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.module1_3_assignmentcards to javafx.fxml;
    exports com.mycompany.module1_3_assignmentcards;
}
