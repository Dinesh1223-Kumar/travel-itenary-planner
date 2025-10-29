package com.example.demo.service;

import com.example.demo.model.Trip;
import com.example.demo.repository.TripRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TripService {

    @Autowired
    private TripRepository repo;

    public Trip save(Trip trip) { return repo.save(trip); }

    public List<Trip> getAll() { return repo.findAll(); }

    public Optional<Trip> getById(Long id) { return repo.findById(id); }

    public void delete(Long id) { repo.deleteById(id); }

    public double getTotalBudget(Long tripId) {
        return repo.findById(tripId)
                .map(trip -> trip.getDays().stream()
                        .flatMap(day -> day.getActivities().stream())
                        .mapToDouble(a -> a.getCost())
                        .sum())
                .orElse(0.0);
    }
}
