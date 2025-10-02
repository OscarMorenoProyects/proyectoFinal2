module patrones.proyecto {
    requires javafx.controls;
    requires javafx.fxml;


    opens patrones.proyecto to javafx.fxml;
    exports patrones.proyecto;
}