package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "activities")
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String timeSlot;
    private String place;
    private Double cost;
    private String notes;

    @ManyToOne
    @JoinColumn(name = "dayplan_id")
    private DayPlan dayPlan;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }

    public String getPlace() { return place; }
    public void setPlace(String place) { this.place = place; }

    public Double getCost() { return cost; }
    public void setCost(Double cost) { this.cost = cost; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public DayPlan getDayPlan() { return dayPlan; }
    public void setDayPlan(DayPlan dayPlan) { this.dayPlan = dayPlan; }
}
