package com.cabcruise.cabcruise;

import org.springframework.stereotype.Service;

@Service
public class FareService {
    public double calculateFare(double distance) {
        return distance * 15.0;
    }
}

