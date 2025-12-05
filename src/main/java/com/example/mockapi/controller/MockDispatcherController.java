package com.example.mockapi.controller;

import com.example.mockapi.entity.MockRoute;
import com.example.mockapi.service.MockRouteService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class MockDispatcherController {

    private final MockRouteService service;
    private final ObjectMapper mapper;

    @RequestMapping("/api/**")
    public ResponseEntity<?> handleAll(HttpServletRequest request) {

        // 🚫 1. Ignore dashboard UI routes
        String uri = request.getRequestURI();
        if (uri.startsWith("/dashboard") || uri.equals("/") || uri.startsWith("/static")) {
            return null; // allow Spring MVC to process normally
        }

        // ✔️ 2. Continue mock logic
        String method = request.getMethod();
        String path = request.getRequestURI();

        Optional<MockRoute> match = service.findRoute(method, path);

        if (match.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "No mock defined for: " + method + " " + path));
        }

        MockRoute r = match.get();

        Object body;
        try {
            body = mapper.readValue(r.getResponseBody(), Object.class);
        } catch (Exception e) {
            body = r.getResponseBody();
        }

        return ResponseEntity.status(r.getStatusCode()).body(body);
    }
}
