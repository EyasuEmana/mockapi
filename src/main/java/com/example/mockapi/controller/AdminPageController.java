package com.example.mockapi.controller;

import com.example.mockapi.entity.MockRoute;
import com.example.mockapi.repository.MockRouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("") // root controller
public class AdminPageController {

    private final MockRouteRepository repo;

    @GetMapping({"/", "/dashboard"})
    public String home(Model model) {
        List<MockRoute> routes = repo.findAll();
        model.addAttribute("routes", routes);
        return "dashboard";  // dashboard.html
    }

    @GetMapping("/dashboard/create")
    public String createPage() {
        return "create";  // create.html
    }
}


