package com.flight.flightreservation.service.impl;

import com.flight.flightreservation.entity.Booking;
import com.flight.flightreservation.entity.Flight;
import com.flight.flightreservation.repository.BookingRepository;
import com.flight.flightreservation.repository.FlightRepository;
import com.flight.flightreservation.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public Booking bookFlight(Booking booking) {

        Flight flight = flightRepository.findById(booking.getFlightId()).orElse(null);

        if (flight == null) {
            throw new RuntimeException("Flight not found");
        }

        if (flight.getAvailableSeats() < booking.getNumberOfSeats()) {
            throw new RuntimeException("Not enough seats available");
        }

        flight.setAvailableSeats(
                flight.getAvailableSeats() - booking.getNumberOfSeats());

        flightRepository.save(flight);

        booking.setBookingStatus("BOOKED");

        return bookingRepository.save(booking);
    }

    @Override
    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    @Override
    public void cancelBooking(Long bookingId) {

        Booking booking = bookingRepository.findById(bookingId).orElse(null);

        if (booking != null) {

            Flight flight = flightRepository.findById(booking.getFlightId()).orElse(null);

            if (flight != null) {
                flight.setAvailableSeats(
                        flight.getAvailableSeats() + booking.getNumberOfSeats());

                flightRepository.save(flight);
            }

            booking.setBookingStatus("CANCELLED");
            bookingRepository.save(booking);
        }
    }
}