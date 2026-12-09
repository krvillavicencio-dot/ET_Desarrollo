module com.ejemplo.HungerGames {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.ejemplo.HungerGames to javafx.fxml;
    exports com.ejemplo.HungerGames;
}