package com.flight.flightreservation.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flight.flightreservation.entity.Flight;
import com.flight.flightreservation.repository.FlightRepository;
import com.flight.flightreservation.service.FlightService;

@Service
public class FlightServiceImpl implements FlightService {

    @Autowired
    private FlightRepository flightRepository;

    @Override
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    @Override
    public Flight getFlightById(Long id) {
        return flightRepository.findById(id).orElse(null);
    }

    @Override
    public Flight saveFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    @Override
    public Flight updateFlight(Long id, Flight flight) {

        Flight existingFlight = flightRepository.findById(id).orElse(null);

        if (existingFlight != null) {
            existingFlight.setFlightNumber(flight.getFlightNumber());
            existingFlight.setAirline(flight.getAirline());
            existingFlight.setSource(flight.getSource());
            existingFlight.setDestination(flight.getDestination());
            existingFlight.setDepartureTime(flight.getDepartureTime());
            existingFlight.setArrivalTime(flight.getArrivalTime());
            existingFlight.setPrice(flight.getPrice());
            existingFlight.setAvailableSeats(flight.getAvailableSeats());

            return flightRepository.save(existingFlight);
        }

        return null;
    }

    @Override
    public void deleteFlight(Long id) {
        flightRepository.deleteById(id);
    }

    @Override
    public List<Flight> searchFlights(String source, String destination) {
        return flightRepository.findBySourceAndDestination(source, destination);
    }
}