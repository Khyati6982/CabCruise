package com.cabcruise.cabcruise;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookingServiceTest {

    private BookingRepository bookingRepository;
    private PassengerRepository passengerRepository;
    private FareService fareService;
    private BookingService bookingService;

    @BeforeEach
    void setUp() {
        bookingRepository = mock(BookingRepository.class);
        passengerRepository = mock(PassengerRepository.class);
        fareService = mock(FareService.class);
        bookingService = new BookingService(bookingRepository, passengerRepository, fareService);
    }

    @Test
    void testCreateBooking() {
        Passenger passenger = new Passenger(1, "Test", "test@example.com", "1234567890");
        Booking booking = new Booking(0, "Gadag", "Hubli", null);
        booking.setPassenger(passenger);

        when(passengerRepository.findById(1)).thenReturn(java.util.Optional.of(passenger));
        when(fareService.calculateFare(anyDouble())).thenReturn(150.0);
        when(bookingRepository.save(any(Booking.class))).thenReturn(booking);

        Booking saved = bookingService.createBooking(booking);

        assertEquals("Gadag", saved.getSource());
        assertEquals("Hubli", saved.getDestination());
        assertNotNull(saved.getTravelDate());
    }

    @Test
    void testGetAllBookingsInitiallyEmpty() {
        when(bookingRepository.findAll()).thenReturn(List.of());

        List<Booking> allBookings = bookingService.getAllBookings();
        assertTrue(allBookings.isEmpty());
    }
}
