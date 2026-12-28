package com.campus.eventportal.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name = "events")
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String title;
    @Column(length = 2000) private String description;
    private String venue;
    private LocalDateTime startsAt;
    private LocalDateTime deadline;
    private int capacity;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getVenue() { return venue; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public LocalDateTime getDeadline() { return deadline; }
    public int getCapacity() { return capacity; }
    public void update(String t, String d, String v, LocalDateTime s, LocalDateTime dl, int c) {
        title = t; description = d; venue = v; startsAt = s; deadline = dl; capacity = c;
    }
}
