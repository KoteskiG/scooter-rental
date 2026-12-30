package com.scooter.main_app;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {
    private final AccountService accounts;

    public AuthController(AccountService accounts) {
        this.accounts = accounts;
    }

    @GetMapping("/login")
    String login() {
        return "login";
    }

    @GetMapping("/signup")
    String signup(@ModelAttribute("form") SignupForm form) {
        return "signup";
    }

    @PostMapping("/signup")
    String register(@Valid @ModelAttribute("form") SignupForm form, BindingResult result) {
        if (!form.getPassword().equals(form.getConfirm())) {
            result.rejectValue("confirm", "mismatch", "Passwords don't match");
        }
        if (!result.hasErrors() && !accounts.register(form)) {
            result.reject("failed", "We couldn't create an account with these details");
        }
        return result.hasErrors() ? "signup" : "redirect:/login?registered";
    }
}
