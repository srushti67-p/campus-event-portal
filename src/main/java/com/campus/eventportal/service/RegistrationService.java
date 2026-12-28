package com.campus.eventportal.service;

import com.campus.eventportal.model.*;
import com.campus.eventportal.repository.*;
import com.campus.eventportal.exception.*;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

@Service @Transactional
public class RegistrationService {
    private final RegistrationRepository regs;
    private final EventRepository events;
    private final UserRepository users;
    public RegistrationService(RegistrationRepository regs, EventRepository events, UserRepository users) {
        this.regs = regs; this.events = events; this.users = users;
    }

    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void register(String email, Long eventId) {
        User user = users.findByEmail(email).orElseThrow(() -> new IllegalStateException("User not found"));
        // Lock the event so two students cannot take the last seat together
        Event event = events.lockById(eventId).orElseThrow(() -> new IllegalStateException("Event not found"));
        if (regs.existsByUserIdAndEventId(user.getId(), eventId))
            throw new DuplicateRegistrationException("You've already registered for this event");
        if (LocalDateTime.now().isAfter(event.getDeadline()))
            throw new IllegalStateException("Registration is closed");
        if (regs.countByEventId(eventId) >= event.getCapacity())
            throw new EventFullException("This event is full");
        regs.save(new Registration(user, event));
    }
    public void cancel(String email, Long eventId) { regs.deleteByUserEmailAndEventId(email, eventId); }
    public List<Registration> mine(String email) { return regs.findByUserEmail(email); }
    public List<Registration> forEvent(Long id) { return regs.findByEventId(id); }
}
