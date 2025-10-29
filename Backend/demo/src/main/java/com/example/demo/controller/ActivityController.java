package com.example.demo.controller;

import com.example.demo.model.Activity;
import com.example.demo.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins = "http://localhost:3000")
public class ActivityController {

    @Autowired
    private ActivityService service;

    @PostMapping
    public Activity addActivity(@RequestBody Activity activity) { return service.save(activity); }

    @GetMapping
    public List<Activity> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Optional<Activity> getById(@PathVariable Long id) { return service.getById(id); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
