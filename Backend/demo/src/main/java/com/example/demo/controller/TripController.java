package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.demo.model.*;
import com.example.demo.repository.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TripController {

    @Autowired
    private TripRepository tripRepo;

    // Create a Trip
    @PostMapping("/trips")
    public Trip createTrip(@RequestBody Trip trip) {
        if(trip.getDays() != null) {
            trip.getDays().forEach(day -> day.setTrip(trip));
            trip.getDays().forEach(day -> {
                if(day.getActivities() != null) {
                    day.getActivities().forEach(act -> act.setDayPlan(day));
                }
            });
        }
        return tripRepo.save(trip);
    }

    // Get all trips
    @GetMapping("/trips")
    public List<Trip> getAllTrips() {
        return tripRepo.findAll();
    }

    // Get trip by id
    @GetMapping("/trips/{id}")
    public Trip getTrip(@PathVariable Long id) {
        return tripRepo.findById(id).orElse(null);
    }

    // Delete trip
    @DeleteMapping("/trips/{id}")
    public String deleteTrip(@PathVariable Long id) {
        tripRepo.deleteById(id);
        return "Trip deleted successfully";
    }
}
