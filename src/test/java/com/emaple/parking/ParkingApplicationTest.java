package com.emaple.parking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ParkingApplicationTest {

    @Test
    void testTwoWheelerOneHour() {
        assertEquals(20.0,
                ParkingApplication.calculateParkingFee("2-wheeler", 1));
    }

    @Test
    void testFourWheelerOneHour() {
        assertEquals(40.0,
                ParkingApplication.calculateParkingFee("4-wheeler", 1));
    }

    @Test
    void testTwoWheelerMultipleHours() {
        assertEquals(60.0,
                ParkingApplication.calculateParkingFee("2-wheeler", 3));
    }

    @Test
    void testFourWheelerMultipleHours() {
        assertEquals(120.0,
                ParkingApplication.calculateParkingFee("4-wheeler", 3));
    }

    @Test
    void testPartialHourRounding() {
        assertEquals(40.0,
                ParkingApplication.calculateParkingFee("2-wheeler", 1.5));
    }

    @Test
    void testZeroDuration() {
        assertThrows(IllegalArgumentException.class,
                () -> ParkingApplication.calculateParkingFee("2-wheeler", 0));
    }

    @Test
    void testNegativeDuration() {
        assertThrows(IllegalArgumentException.class,
                () -> ParkingApplication.calculateParkingFee("4-wheeler", -2));
    }

    @Test
    void testInvalidVehicleType() {
        assertThrows(IllegalArgumentException.class,
                () -> ParkingApplication.calculateParkingFee("Bus", 2));
    }
}

