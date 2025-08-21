package com.cabcruise.cabcruise;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FareServiceTest {

    private FareService fareService;

    @BeforeEach
    void setUp() {
        fareService = new FareService();
    }

    @Test
    void testCalculateFare() {
        assertEquals(150.0, fareService.calculateFare(10.0), 0.01);
    }
}

