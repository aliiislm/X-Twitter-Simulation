module com.example.xsimulation {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.media;
    requires java.sql;
    requires mysql.connector.java;
//    requires com.example.xsimulation;


    opens com.example.xsimulation to javafx.fxml;
    opens com.example.xsimulation.View to javafx.fxml;

    exports com.example.xsimulation;
    exports com.example.xsimulation.View;
    exports com.example.xsimulation.Model;
    opens com.example.xsimulation.Model to javafx.fxml;
}