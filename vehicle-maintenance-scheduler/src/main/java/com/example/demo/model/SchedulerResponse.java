package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class SchedulerResponse {

    private List<Vehicle> selectedVehicles;

    private int totalDuration;

    private int totalImpact;
}