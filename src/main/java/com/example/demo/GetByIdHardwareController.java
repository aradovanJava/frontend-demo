package com.example.demo;

import hr.algebra.dujmovic.confapp.model.Hardware;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GetByIdHardwareController {

    @FXML
    private TextField hardwareIdTextField;

    @FXML
    private TextField hardwareNameTextField;

    @FXML
    private TextField hardwarePriceTextField;

    public void getHardwareById() {
        Long hardwareId = Long.parseLong(hardwareIdTextField.getText());

        List<HttpMessageConverter<?>> messageConverters = new ArrayList<>();
        MappingJackson2HttpMessageConverter converter =
                new MappingJackson2HttpMessageConverter();
        List<MediaType> mediaTypes = new ArrayList<>();
        mediaTypes.add(MediaType.ALL);
        converter.setSupportedMediaTypes(mediaTypes);
        messageConverters.add(converter);

        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setMessageConverters(messageConverters);

        String restEndpointUrl = "http://localhost:8081/hardware/" + hardwareId;

        ResponseEntity<Hardware> hardwareResponse =
                restTemplate.getForEntity(restEndpointUrl, Hardware.class);

        System.out.println("Hardware name: " + hardwareResponse.getBody().getName());
        System.out.println("Hardware type: " + hardwareResponse.getBody().getPrice());

        hardwareNameTextField.setText(hardwareResponse.getBody().getName());
        hardwarePriceTextField.setText(String.valueOf(hardwareResponse.getBody().getPrice()));
    }

}
