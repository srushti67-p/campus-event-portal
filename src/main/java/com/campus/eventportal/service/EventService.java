package com.campus.eventportal.service;

import com.campus.eventportal.model.*;
import com.campus.eventportal.repository.*;
import com.campus.eventportal.dto.EventRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @Transactional
public class EventService {
    private final EventRepository events;
    private final RegistrationRepository regs;
    public EventService(EventRepository events, RegistrationRepository regs) { this.events = events; this.regs = regs; }

    public List<Event> all() { return events.findAllByOrderByStartsAtAsc(); }
    public Event get(Long id) {
        return events.findById(id).orElseThrow(() -> new IllegalStateException("Event not found"));
    }
    public void save(Long id, EventRequest r) {
        Event e = id == null ? new Event()
            : events.lockById(id).orElseThrow(() -> new IllegalStateException("Event not found"));
        if (r.getDeadline().isAfter(r.getStartsAt()))
            throw new IllegalStateException("Deadline must be before the event starts");
        if (id != null && r.getCapacity() < regs.countByEventId(id))
            throw new IllegalStateException("Capacity is below the current registrations");
        e.update(r.getTitle(), r.getDescription(), r.getVenue(), r.getStartsAt(), r.getDeadline(), r.getCapacity());
        events.save(e);
    }
    public void delete(Long id) { regs.deleteByEventId(id); events.deleteById(id); }
}
