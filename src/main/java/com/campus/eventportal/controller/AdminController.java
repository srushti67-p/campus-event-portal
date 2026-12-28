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
import com.campus.eventportal.model.Event;
import org.springframework.http.ResponseEntity;

@Controller @RequestMapping("/admin")
public class AdminController {
    private final EventService events;
    private final RegistrationService regs;
    public AdminController(EventService events, RegistrationService regs) { this.events = events; this.regs = regs; }

    @GetMapping String dashboard(Model m) {
        m.addAttribute("events", events.all()); m.addAttribute("form", new EventRequest()); return "admin-dashboard";
    }
    @GetMapping("/events/{id}") String edit(@PathVariable Long id, Model m) {
        Event e = events.get(id);
        EventRequest f = new EventRequest();
        f.setTitle(e.getTitle()); f.setDescription(e.getDescription()); f.setVenue(e.getVenue());
        f.setStartsAt(e.getStartsAt()); f.setDeadline(e.getDeadline()); f.setCapacity(e.getCapacity());
        m.addAttribute("events", events.all()); m.addAttribute("form", f); m.addAttribute("editId", id);
        return "admin-dashboard";
    }
    @PostMapping("/events")
    String save(@RequestParam(required = false) Long id, @Valid @ModelAttribute("form") EventRequest form,
                BindingResult errors, Model m) {
        if (errors.hasErrors()) {
            m.addAttribute("events", events.all()); m.addAttribute("editId", id); return "admin-dashboard";
        }
        events.save(id, form);
        return "redirect:/admin";
    }
    @PostMapping("/events/{id}/delete") String delete(@PathVariable Long id) {
        events.delete(id); return "redirect:/admin";
    }
    @GetMapping("/events/{id}/export") ResponseEntity<String> export(@PathVariable Long id) {
        StringBuilder csv = new StringBuilder("Name,PRN,Email\n");
        regs.forEvent(id).forEach(r -> csv.append(cell(r.getUser().getName())).append(',')
            .append(cell(r.getUser().getPrn())).append(',').append(cell(r.getUser().getEmail())).append('\n'));
        return ResponseEntity.ok().header("Content-Type", "text/csv; charset=UTF-8")
            .header("Content-Disposition", "attachment; filename=participants.csv").body(csv.toString());
    }
    private String cell(String s) {
        if (s.matches("(?s)^[=+\\-@].*")) s = "'" + s;
        return '"' + s.replace("\"", "\"\"") + '"';
    }
}
