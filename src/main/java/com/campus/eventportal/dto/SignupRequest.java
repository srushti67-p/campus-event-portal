package com.campus.eventportal.dto;

import jakarta.validation.constraints.*;

public class SignupRequest {
    @NotBlank private String name;
    @NotBlank @Email private String email;
    @NotBlank private String prn;
    @Size(min = 8, max = 64) @NotNull private String password;

    public String getName() { return name; }
    public void setName(String v) { name = v; }
    public String getEmail() { return email; }
    public void setEmail(String v) { email = v; }
    public String getPrn() { return prn; }
    public void setPrn(String v) { prn = v; }
    public String getPassword() { return password; }
    public void setPassword(String v) { password = v; }
}
