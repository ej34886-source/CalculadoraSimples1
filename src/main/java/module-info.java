module com.example.calculadorasimples1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.calculadorasimples1 to javafx.fxml;
    exports com.example.calculadorasimples1;
}