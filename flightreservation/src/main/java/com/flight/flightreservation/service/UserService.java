package com.flight.flightreservation.service;

import com.flight.flightreservation.entity.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);
}