package com.cabcruise.cabcruise;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PassengerRepository passengerRepository;
    private final FareService fareService;

    public BookingService(BookingRepository bookingRepository, PassengerRepository passengerRepository, FareService fareService) {
        this.bookingRepository = bookingRepository;
        this.passengerRepository = passengerRepository;
        this.fareService = fareService;
    }

    public Booking createBooking(Booking booking) {
    	if(booking.getTravelDate() == null) {
    		booking.setTravelDate(LocalDate.now());
    	}
        

        if (booking.getPassenger() != null && booking.getPassenger().getPassengerId() != 0) {
            Passenger passenger = passengerRepository.findById(booking.getPassenger().getPassengerId())
                    .orElseThrow(() -> new RuntimeException("Passenger Not Found"));
            booking.setPassenger(passenger);
        }

        // Calculate distance based on source and destination
        double distance = calculateDistance(booking.getSource(), booking.getDestination());

        // Calculate fare using FareService
        double fare = fareService.calculateFare(distance);
        booking.setFare(fare); // Set fare in Booking object

        System.out.println("Booking from " + booking.getSource() + " to " + booking.getDestination());
        System.out.println("Distance: " + distance + " km");
        System.out.println("Fare calculated via microservice: ₹" + fare);

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Hardcoded distance lookup
    private double calculateDistance(String source, String destination) {
        source = source.trim().toLowerCase();
        destination = destination.trim().toLowerCase();

        if ((source.equals("gadag") && destination.equals("hubli")) || (source.equals("hubli") && destination.equals("gadag"))) {
            return 10.0;
        } else if ((source.equals("bengaluru") && destination.equals("mysuru")) || (source.equals("mysuru") && destination.equals("bengaluru"))) {
            return 150.0;
        } else if ((source.equals("delhi") && destination.equals("agra")) || (source.equals("agra") && destination.equals("delhi"))) {
            return 230.0;
        } else if ((source.equals("mumbai") && destination.equals("pune")) || (source.equals("pune") && destination.equals("mumbai"))) {
            return 120.0;
        }

        // Default fallback
        return 50.0;
    }
}

