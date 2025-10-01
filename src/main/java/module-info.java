module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.demo to javafx.fxml;

    exports game;
    opens game to javafx.fxml;
    exports game.pieces;
    opens game.pieces to javafx.fxml;
}