module edu.jarv.login_fx {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.sql;
    requires java.desktop;


    opens edu.jarv.login_fx to javafx.fxml;
    exports edu.jarv.login_fx;
}