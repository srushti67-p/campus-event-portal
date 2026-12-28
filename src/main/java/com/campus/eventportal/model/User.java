package com.campus.eventportal.model;

import jakarta.persistence.*;

@Entity @Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String name;
    @Column(unique = true, nullable = false) private String email;
    @Column(unique = true, nullable = false) private String prn;
    private String password;
    @Enumerated(EnumType.STRING) private Role role;

    protected User() {}
    public User(String name, String email, String prn, String password, Role role) {
        this.name = name; this.email = email; this.prn = prn; this.password = password; this.role = role;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPrn() { return prn; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
}
