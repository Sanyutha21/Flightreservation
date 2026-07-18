package com.flight.flightreservation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flight.flightreservation.entity.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

    // Add the custom search method here
    List<Flight> findBySourceAndDestination(String source, String destination);

}