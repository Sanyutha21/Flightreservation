package com.flight.flightreservation.service;

import java.util.List;

import com.flight.flightreservation.entity.Flight;

public interface FlightService {

    // Existing methods
    List<Flight> getAllFlights();

    Flight getFlightById(Long id);

    Flight saveFlight(Flight flight);

    Flight updateFlight(Long id, Flight flight);

    void deleteFlight(Long id);

    // Add this new method
    List<Flight> searchFlights(String source, String destination);
}