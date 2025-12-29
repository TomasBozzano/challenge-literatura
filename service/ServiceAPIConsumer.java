package com.libreria_alure.challenge_literatura.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ServiceAPIConsumer {

    public String getDataAPI(String url) {
        //Creamos un cliente
        HttpClient client = HttpClient.newHttpClient();

        //Hacemos la request a la API
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();
        HttpResponse<String> response;

        try {
            //Guardamos la respuesta
            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        String body = response.body();
        return body;
    }
}
