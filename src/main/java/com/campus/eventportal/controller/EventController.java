package com.campus.eventportal.controller;

import com.campus.eventportal.dto.*;
import com.campus.eventportal.service.*;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EventController {
    private final EventService events;
    public EventController(EventService events) { this.events = events; }

    @GetMapping("/events") String list(Model m) { m.addAttribute("events", events.all()); return "events"; }
    @GetMapping("/events/{id}") String details(@PathVariable Long id, Model m) {
        m.addAttribute("event", events.get(id)); return "event-details";
    }
    @GetMapping("/whoami")
    @ResponseBody
    String whoami(org.springframework.security.core.Authentication auth) {
        return auth.getName() + " " + auth.getAuthorities();
    }
}
