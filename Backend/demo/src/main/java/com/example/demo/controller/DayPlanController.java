package com.example.demo.controller;

import com.example.demo.model.DayPlan;
import com.example.demo.service.DayPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/days")
@CrossOrigin(origins = "http://localhost:3000")
public class DayPlanController {

    @Autowired
    private DayPlanService service;

    @PostMapping
    public DayPlan addDay(@RequestBody DayPlan day) { return service.save(day); }

    @GetMapping
    public List<DayPlan> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Optional<DayPlan> getById(@PathVariable Long id) { return service.getById(id); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
