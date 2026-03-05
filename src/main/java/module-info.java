module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires spring.web;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;


    opens com.example.demo to javafx.fxml;
    exports com.example.demo;
    exports hr.algebra.dujmovic.confapp.model;
}
