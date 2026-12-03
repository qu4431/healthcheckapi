package org.example.healthcheckapi.dto;

public record ReadyResponse(String status,
        String database,
        String timestamp) {

}
