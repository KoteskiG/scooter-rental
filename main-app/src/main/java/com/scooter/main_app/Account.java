package com.scooter.main_app;

import jakarta.persistence.*;

@Entity
@Table(name = "accounts")
public class Account {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    private String email;
    @Column(nullable = false)
    private String passwordHash;
    private String firstName;
    private String lastName;
    private int age;

    protected Account() {}

    public Account(SignupForm form, String passwordHash) {
        this.email = form.getEmail();
        this.passwordHash = passwordHash;
        this.firstName = form.getFirstName();
        this.lastName = form.getLastName();
        this.age = form.getAge();
    }

    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
}
