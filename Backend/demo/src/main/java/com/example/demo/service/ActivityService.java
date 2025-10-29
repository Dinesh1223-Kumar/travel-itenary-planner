package com.example.demo.service;

import com.example.demo.model.Activity;
import com.example.demo.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ActivityService {

    @Autowired
    private ActivityRepository repo;

    public Activity save(Activity activity) { return repo.save(activity); }

    public List<Activity> getAll() { return repo.findAll(); }

    public Optional<Activity> getById(Long id) { return repo.findById(id); }

    public void delete(Long id) { repo.deleteById(id); }
}
