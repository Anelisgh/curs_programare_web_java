package com.unibuc.mockexam.model;

import com.sun.tools.attach.AgentInitializationException;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "drivers")
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100, message = "Name must have max 100 characters")
    private String name;

    @NotBlank
    @Size(max = 100, message = "Email must have max 100 characters")
    @Column(unique = true)
    private String email;

    @NotBlank
    @Size(max = 100, message = "City must have max 100 characters")
    private String city;

    public Driver() {
    }

    public Driver(Long id, String name, String email, String city) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
