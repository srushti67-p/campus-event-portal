package com.campus.eventportal.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({DuplicateRegistrationException.class, EventFullException.class, IllegalStateException.class})
    String known(RuntimeException e, RedirectAttributes ra) {
        ra.addFlashAttribute("message", e.getMessage());
        return "redirect:/events";
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    String conflict(RedirectAttributes ra) {
        ra.addFlashAttribute("message", "That record already exists or is in use.");
        return "redirect:/events";
    }
}
