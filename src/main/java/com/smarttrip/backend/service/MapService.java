package com.smarttrip.backend.service;

import org.springframework.stereotype.Service;

@Service
public class MapService {

    public String getRoute(String from, String to) {

        return "Route from " + from + " to " + to +
                " is ready for map integration.";
    }
}