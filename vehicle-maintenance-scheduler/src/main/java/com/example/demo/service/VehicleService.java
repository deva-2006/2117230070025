package com.example.demo.service;

import com.example.demo.client.VehicleApiClient;
import com.example.demo.model.SchedulerResponse;
import com.example.demo.model.Vehicle;
import com.example.demo.model.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleApiClient vehicleApiClient;

    public SchedulerResponse getBestVehicles(int maxHours) {

        VehicleResponse response =
                vehicleApiClient.fetchVehicles();

        List<Vehicle> vehicles =
                response.getVehicles();

        int n = vehicles.size();

        int[][] dp = new int[n + 1][maxHours + 1];

        for (int i = 1; i <= n; i++) {

            Vehicle vehicle = vehicles.get(i - 1);

            for (int w = 1; w <= maxHours; w++) {

                if (vehicle.getDuration() <= w) {

                    dp[i][w] = Math.max(
                            vehicle.getImpact()
                                    + dp[i - 1][w - vehicle.getDuration()],
                            dp[i - 1][w]
                    );

                } else {

                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        List<Vehicle> selectedVehicles =
                new ArrayList<>();

        int w = maxHours;

        for (int i = n; i > 0; i--) {

            if (dp[i][w] != dp[i - 1][w]) {

                Vehicle vehicle = vehicles.get(i - 1);

                selectedVehicles.add(vehicle);

                w -= vehicle.getDuration();
            }
        }

        int totalDuration = 0;
        int totalImpact = 0;

        for (Vehicle vehicle : selectedVehicles) {

            totalDuration += vehicle.getDuration();

            totalImpact += vehicle.getImpact();
        }

        return new SchedulerResponse(
                selectedVehicles,
                totalDuration,
                totalImpact
        );
    }
}