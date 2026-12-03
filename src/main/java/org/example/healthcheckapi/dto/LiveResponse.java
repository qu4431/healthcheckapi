package org.example.healthcheckapi.dto;

public record LiveResponse(
        String status,
        String timestamp) {

}
