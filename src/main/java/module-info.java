module ec.edu.espoch.interfaceone {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.interfaceone to javafx.fxml;
    exports ec.edu.espoch.interfaceone;
}
