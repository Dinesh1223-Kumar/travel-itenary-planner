package com.example.demo.service;

import com.example.demo.model.DayPlan;
import com.example.demo.repository.DayPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class DayPlanService {

    @Autowired
    private DayPlanRepository repo;

    public DayPlan save(DayPlan dayPlan) { return repo.save(dayPlan); }

    public List<DayPlan> getAll() { return repo.findAll(); }

    public Optional<DayPlan> getById(Long id) { return repo.findById(id); }

    public void delete(Long id) { repo.deleteById(id); }
}
