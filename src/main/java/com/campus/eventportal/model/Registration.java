package com.campus.eventportal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "registrations", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "event_id"}))
public class Registration {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false) private User user;
    @ManyToOne(optional = false) private Event event;

    protected Registration() {}
    public Registration(User user, Event event) { this.user = user; this.event = event; }
    public User getUser() { return user; }
    public Event getEvent() { return event; }
}
