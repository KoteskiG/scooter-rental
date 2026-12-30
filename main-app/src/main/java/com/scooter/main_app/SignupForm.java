package com.scooter.main_app;

import jakarta.validation.constraints.*;
import java.util.Locale;

public class SignupForm {
    private static final String NAME = "\\p{L}[\\p{L} '-]{1,49}";

    @Pattern(regexp = NAME, message = "Use 2-50 letters")
    private String firstName = "";
    @Pattern(regexp = NAME, message = "Use 2-50 letters")
    private String lastName = "";
    @NotNull(message = "Enter your age")
    @Min(value = 16, message = "You must be at least 16")
    @Max(value = 100, message = "Enter a real age")
    private Integer age = null;
    @NotBlank(message = "Enter your email")
    @Size(max = 254)
    @Email(regexp = ".+@.+\\..+", message = "Enter a valid email")
    private String email = "";
    @Pattern(regexp = "(?=.*[A-Za-z])(?=.*\\d)[!-~]{8,64}", message = "8-64 characters with a letter and a number")
    private String password = "";
    @NotNull
    private String confirm = "";

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName.trim(); }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName.trim(); }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email.trim().toLowerCase(Locale.ROOT); }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getConfirm() { return confirm; }
    public void setConfirm(String confirm) { this.confirm = confirm; }
}
