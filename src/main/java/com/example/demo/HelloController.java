package com.example.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import hr.algebra.dujmovic.confapp.model.Hardware;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

public class HelloController implements Initializable {

    @FXML
    private Label welcomeText;

    @FXML
    private TableView<Hardware> hardwareTable;

    @FXML
    private TableColumn<Hardware, String> nameColumn;

    @FXML
    private TableColumn<Hardware, String> priceColumn;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");

        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8081/hardware"))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper objectMapper = new ObjectMapper();
            Hardware[] hardwareArray =
                    objectMapper.readValue(response.body(), Hardware[].class);

            for (Hardware hardware : hardwareArray) {
                System.out.println("Hardware name: " + hardware.getName());
                System.out.println("Hardware price: " + hardware.getPrice());
            }

            List<Hardware> hardwares = Arrays.asList(hardwareArray);
            ObservableList<Hardware> hardwareList =
                    FXCollections.observableArrayList(hardwares);

            hardwareTable.setItems(hardwareList);

        } catch (Exception e) {
            e.printStackTrace();
            welcomeText.setText("Error fetching hardware data!");
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    }
}