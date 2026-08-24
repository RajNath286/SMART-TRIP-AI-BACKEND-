package com.smarttrip.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class TripController {

    @GetMapping("/api/trip")
    public TripResponse planTrip(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam int days) {

        return new TripResponse(
                "success",
                "Trip plan created successfully!",
                from,
                to,
                days,
                "Route from " + from + " to " + to + " is ready for map integration."
        );
    }

    public record TripResponse(
            String status,
            String message,
            String from,
            String to,
            int days,
            String route
    ) {
    }
}