package com.campus.eventportal.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

public class EventRequest {
    @NotBlank @Size(max = 200) private String title;
    @Size(max = 2000) private String description;
    @NotBlank private String venue;
    @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) private LocalDateTime startsAt;
    @NotNull @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) private LocalDateTime deadline;
    @Min(1) private int capacity = 50;

    public String getTitle() { return title; }
    public void setTitle(String v) { title = v; }
    public String getDescription() { return description; }
    public void setDescription(String v) { description = v; }
    public String getVenue() { return venue; }
    public void setVenue(String v) { venue = v; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public void setStartsAt(LocalDateTime v) { startsAt = v; }
    public LocalDateTime getDeadline() { return deadline; }
    public void setDeadline(LocalDateTime v) { deadline = v; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int v) { capacity = v; }
}
