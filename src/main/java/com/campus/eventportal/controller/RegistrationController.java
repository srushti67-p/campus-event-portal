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
public class RegistrationController {
    private final RegistrationService service;
    public RegistrationController(RegistrationService service) { this.service = service; }

    @PostMapping("/events/{id}/register")
    String register(@PathVariable Long id, Principal p, RedirectAttributes ra) {
        service.register(p.getName(), id);
        ra.addFlashAttribute("message", "Registered successfully");
        return "redirect:/my-registrations";
    }
    @PostMapping("/events/{id}/cancel")
    String cancel(@PathVariable Long id, Principal p) {
        service.cancel(p.getName(), id); return "redirect:/my-registrations";
    }
    @GetMapping("/my-registrations")
    String mine(Principal p, Model m) { m.addAttribute("regs", service.mine(p.getName())); return "my-registrations"; }
}
