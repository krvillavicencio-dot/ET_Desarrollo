module com.ejemplo.pruebagithub {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ejemplo.pruebagithub to javafx.fxml;
    exports com.ejemplo.pruebagithub;
}