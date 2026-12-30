package com.scooter.main_app;

import java.security.Principal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {
    @Value("${carto.key}")
    private String cartoKey;

    @GetMapping("/")
    String map(Model model, Principal principal) {
        if (principal != null) model.addAttribute("username", principal.getName());
        model.addAttribute("cartoKey", cartoKey);
        return "map";
    }

    @GetMapping("/rent/{id}")
    String rent(@PathVariable long id) {
        return "rent";
    }
}
