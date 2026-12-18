module org.example.smartmobilitymanager {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.smartmobilitymanager to javafx.fxml;
    exports org.example.smartmobilitymanager;
}