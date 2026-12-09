module com.mycompany.mccallummod10javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.mycompany.mccallummod10javafx to javafx.fxml;
    exports com.mycompany.mccallummod10javafx;
}