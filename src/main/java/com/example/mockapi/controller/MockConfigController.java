package com.example.mockapi.controller;

import com.example.mockapi.dto.MockRouteRequest;
import com.example.mockapi.entity.MockRoute;
import com.example.mockapi.service.MockRouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class MockConfigController {

    private final MockRouteService service;


    @PostMapping(value = "/configure", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_FORM_URLENCODED_VALUE})
    public ResponseEntity<?> configure(@Valid @RequestBody MockRouteRequest request) {
        MockRoute saved = service.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "id", saved.getId(),
                "name", saved.getName(),
                "path", saved.getPath(),
                "method", saved.getMethod(),
                "status", saved.getStatus()
        ));
    }
}

