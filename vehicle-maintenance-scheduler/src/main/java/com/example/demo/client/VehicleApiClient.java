package com.example.demo.client;

import com.example.demo.model.VehicleResponse;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class VehicleApiClient {

    private final String VEHICLE_API =
            "http://20.207.122.201/evaluation-service/vehicles";

    private final String TOKEN =
            "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJNYXBDbGFpbXMiOnsiYXVkIjoiaHR0cDovLzIwLjI0NC41Ni4xNDQvZXZhbHVhdGlvbi1zZXJ2aWNlIiwiZW1haWwiOiJkZXZhLnMuMjAyMy5haWRzQHJpdGNoZW5uYWkuZWR1LmluIiwiZXhwIjoxNzc4MDQ2MzUyLCJpYXQiOjE3NzgwNDU0NTIsImlzcyI6IkFmZm9yZCBNZWRpY2FsIFRlY2hub2xvZ2llcyBQcml2YXRlIExpbWl0ZWQiLCJqdGkiOiJjYjNlYzA1MC03MGUzLTRlZTUtYmZkMS01MDExMGU2NjUxZGIiLCJsb2NhbGUiOiJlbi1JTiIsIm5hbWUiOiJ5b3VyIG5hbWUiLCJzdWIiOiIxZDkyODE1MC1lZDA2LTQ0NDItYjgwMC1iYWY5Mjc0ZDVhZjYifSwiZW1haWwiOiJkZXZhLnMuMjAyMy5haWRzQHJpdGNoZW5uYWkuZWR1LmluIiwibmFtZSI6InlvdXIgbmFtZSIsInJvbGxObyI6IjIxMTcyMzAwNzAwMjUiLCJhY2Nlc3NDb2RlIjoiQlRDRHFUIiwiY2xpZW50SUQiOiIxZDkyODE1MC1lZDA2LTQ0NDItYjgwMC1iYWY5Mjc0ZDVhZjYiLCJjbGllbnRTZWNyZXQiOiJEeVhCR0pCSE1uYnFCRVNoIn0.SHmvmDRyyPApvHpz6nk-cOiMryFZPDjKKemUEul_yC4";

    public VehicleResponse fetchVehicles() {

        try {

            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();

            headers.setBearerAuth(TOKEN);

            HttpEntity<String> entity =
                    new HttpEntity<>(headers);

            ResponseEntity<VehicleResponse> response =
                    restTemplate.exchange(
                            VEHICLE_API,
                            HttpMethod.GET,
                            entity,
                            VehicleResponse.class
                    );

            System.out.println(response.getBody());

            return response.getBody();

        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
    }
}