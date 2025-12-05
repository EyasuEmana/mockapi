package com.example.mockapi.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class MockRouteRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String method;

    @NotBlank
    private String path;

    @NotBlank
    @Pattern(regexp = "success|failure")
    private String status;

    @Min(100)
    @Max(599)
    private int statusCode;

    @NotNull
    private Object responseBody;

    // getters and setters
}

