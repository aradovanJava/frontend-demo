package com.example.demo;

import hr.algebra.dujmovic.confapp.model.Hardware;
import hr.algebra.dujmovic.confapp.model.Type;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PostHardwareController {

    @FXML
    private TextField hardwareName;
    @FXML
    private TextField hardwareType;
    @FXML
    private TextField code;
    @FXML
    private TextField price;
    @FXML
    private TextField stock;

    public void sendPostRequest() {

        List<HttpMessageConverter<?>> messageConverters = new ArrayList<>();
        MappingJackson2HttpMessageConverter converter =
                new MappingJackson2HttpMessageConverter();
        List<MediaType> mediaTypes = new ArrayList<>();
        //mediaTypes.add(MediaType.ALL);
        mediaTypes.add(MediaType.APPLICATION_JSON);
        converter.setSupportedMediaTypes(mediaTypes);
        messageConverters.add(converter);

        RestTemplate restTemplate = new RestTemplate();
        restTemplate.setMessageConverters(messageConverters);

        String restEndpointUrl = "http://localhost:8081/hardware";

        Hardware newHardware = new Hardware();
        newHardware.setName(hardwareName.getText());
        newHardware.setCode(code.getText());
        newHardware.setStock(Long.parseLong(stock.getText()));
        newHardware.setType(Type.valueOf(hardwareType.getText()));
        newHardware.setPrice(new BigDecimal(price.getText()));

        ResponseEntity<Hardware> hardwareArrayResponse =
                restTemplate.postForEntity(restEndpointUrl, newHardware, Hardware.class);
    }

}
