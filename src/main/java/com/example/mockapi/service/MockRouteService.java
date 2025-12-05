package com.example.mockapi.service;

import com.example.mockapi.dto.MockRouteRequest;
import com.example.mockapi.entity.MockRoute;
import com.example.mockapi.repository.MockRouteRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.Optional;

@Service
public class MockRouteService {

    private final MockRouteRepository repo;
    private final ObjectMapper mapper;

    public MockRouteService(MockRouteRepository repo, ObjectMapper mapper) {
        this.repo = repo;
        this.mapper = mapper;
    }

    @Transactional
    public MockRoute save(MockRouteRequest req) {

        JsonNode bodyNode;
        Object rb = req.getResponseBody();

        try {
            if (rb instanceof String str) {
                bodyNode = mapper.readTree(str); // parse string to JSON
            } else {
                bodyNode = mapper.valueToTree(rb); // convert Map/POJO to JSON
            }
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Invalid JSON in responseBody", e);
        }

        MockRoute route = new MockRoute();
        route.setName(req.getName());
        route.setMethod(req.getMethod().toUpperCase());
        route.setPath(req.getPath());
        route.setStatus(req.getStatus());
        route.setStatusCode(req.getStatusCode());
        route.setResponseBody(String.valueOf(bodyNode));
        route.setUpdatedAt(OffsetDateTime.now());

        return repo.save(route);
    }

    public Optional<MockRoute> findRoute(String method, String path) {
        return repo.findTopByMethodAndPathOrderByUpdatedAtDesc(method, path);
    }
}