package com.example.demo.service;

import com.example.demo.model.LogRequest;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class LoggingService {

    private final String LOG_API =
            "http://20.207.122.201/evaluation-service/logs";

    private final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJNYXBDbGFpbXMiOnsiYXVkIjoiaHR0cDovLzIwLjI0NC41Ni4xNDQvZXZhbHVhdGlvbi1zZXJ2aWNlIiwiZW1haWwiOiJkZXZhLnMuMjAyMy5haWRzQHJpdGNoZW5uYWkuZWR1LmluIiwiZXhwIjoxNzc4MDQ0ODM5LCJpYXQiOjE3NzgwNDM5MzksImlzcyI6IkFmZm9yZCBNZWRpY2FsIFRlY2hub2xvZ2llcyBQcml2YXRlIExpbWl0ZWQiLCJqdGkiOiI2OWIzYzFmYi03MmI4LTQ4ZjYtODIzYy04ZTI5ZDFhNDQ4Y2IiLCJsb2NhbGUiOiJlbi1JTiIsIm5hbWUiOiJ5b3VyIG5hbWUiLCJzdWIiOiIxZDkyODE1MC1lZDA2LTQ0NDItYjgwMC1iYWY5Mjc0ZDVhZjYifSwiZW1haWwiOiJkZXZhLnMuMjAyMy5haWRzQHJpdGNoZW5uYWkuZWR1LmluIiwibmFtZSI6InlvdXIgbmFtZSIsInJvbGxObyI6IjIxMTcyMzAwNzAwMjUiLCJhY2Nlc3NDb2RlIjoiQlRDRHFUIiwiY2xpZW50SUQiOiIxZDkyODE1MC1lZDA2LTQ0NDItYjgwMC1iYWY5Mjc0ZDVhZjYiLCJjbGllbnRTZWNyZXQiOiJEeVhCR0pCSE1uYnFCRVNoIn0.waGDCabIuy31OgIeIM9V-ROTA1MR5CatuYUBprXjVfI";

    public void log(String stack,
                    String level,
                    String packageName,
                    String message) {

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        headers.setBearerAuth(TOKEN);

        LogRequest request = new LogRequest(
                stack,
                level,
                packageName,
                message
        );

        HttpEntity<LogRequest> entity =
                new HttpEntity<>(request, headers);

        try {

            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            LOG_API,
                            entity,
                            String.class
                    );

            System.out.println(response.getBody());

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }
    }
}