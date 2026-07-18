package com.flight.flightreservation.service;

import com.flight.flightreservation.entity.Booking;

import java.util.List;

public interface BookingService {

    Booking bookFlight(Booking booking);

    List<Booking> getBookingsByUserId(Long userId);

    void cancelBooking(Long bookingId);

}