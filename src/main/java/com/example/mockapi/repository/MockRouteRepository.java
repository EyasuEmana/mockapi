package com.example.mockapi.repository;

import com.example.mockapi.entity.MockRoute;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MockRouteRepository extends JpaRepository<MockRoute, Long> {

    Optional<MockRoute> findTopByMethodAndPathOrderByUpdatedAtDesc(
            String method,
            String path
    );
}
