package com.example.demo.controller;

import com.example.demo.model.SchedulerResponse;
import com.example.demo.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping("/best-vehicles")
    public SchedulerResponse getBestVehicles(
            @RequestParam int maxHours
    ) {

        return vehicleService.getBestVehicles(maxHours);
    }
}