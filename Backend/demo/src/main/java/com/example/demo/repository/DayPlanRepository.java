package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.DayPlan;
import java.util.List;

public interface DayPlanRepository extends JpaRepository<DayPlan, Long> {
    List<DayPlan> findByTripId(Long tripId);
}
