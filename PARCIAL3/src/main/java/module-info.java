module co.edu.uniquindio.parcial3 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;

    opens co.edu.uniquindio.parcial3 to javafx.fxml;
    opens co.edu.uniquindio.parcial3.Controller to javafx.fxml;
    exports co.edu.uniquindio.parcial3.App;
}
