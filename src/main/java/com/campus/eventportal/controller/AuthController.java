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
public class AuthController {
    private final UserService users;
    public AuthController(UserService users) { this.users = users; }

    @GetMapping("/") String home() { return "redirect:/events"; }
    @GetMapping("/login") String login() { return "login"; }
    @GetMapping("/signup") String form(Model m) { m.addAttribute("form", new SignupRequest()); return "signup"; }

    @PostMapping("/signup")
    String signup(@Valid @ModelAttribute("form") SignupRequest form, BindingResult errors) {
        if (errors.hasErrors()) return "signup";
        try { users.register(form); }
        catch (IllegalStateException e) { errors.reject("taken", e.getMessage()); return "signup"; }
        return "redirect:/login?created";
    }
}
