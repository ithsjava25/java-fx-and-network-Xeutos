package com.example;

import io.github.cdimascio.dotenv.Dotenv;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

/**
 * Model layer: encapsulates application data and business logic.
 */
public class HelloModel {

    public final String hostName;

    public HelloModel(){
        Dotenv dotenv = Dotenv.load();
        hostName = Objects.requireNonNull(dotenv.get("HOST_NAME"));
    }

    public void sendMessage(){
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .POST(HttpRequest.BodyPublishers.ofString("Hello world"))
                .uri(URI.create(hostName + "/elias"))
                .build();
        try {
            String respone = String.valueOf(client.send(httpRequest, HttpResponse.BodyHandlers.ofString()));
        } catch (IOException e) {
            System.out.println("Error sending message");
        } catch (InterruptedException e) {
            System.out.println();
        }

    }
//    public void send(String baseUrl, NtfyMessages messages) {
//        HttpRequest request = HttpRequest.newBuilder()
//                .uri(URI.create(ensureNoTrailingSlash(baseUrl)))
//                .header("Content-Type", application/json)
//                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
//                .build();
//    }

    
}
