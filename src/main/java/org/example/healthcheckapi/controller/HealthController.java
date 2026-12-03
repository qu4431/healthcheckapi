package org.example.healthcheckapi.controller;

import org.example.healthcheckapi.dto.LiveResponse;
import org.example.healthcheckapi.dto.ReadyResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/healthz")
public class HealthController {

    @GetMapping("/live")
    public ResponseEntity<LiveResponse> getLive() {
        LiveResponse response = new LiveResponse("alive", DateTimeFormatter
                .ofPattern("yyyy-MM-dd'T'HH:mm:ssxxx").format(ZonedDateTime.now()));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ready")
    public ResponseEntity<ReadyResponse> getReady() {
        ReadyResponse response = new ReadyResponse("ready", "not_connected_yet", DateTimeFormatter
                .ofPattern("yyyy-MM-dd'T'HH:mm:ssxxx").format(ZonedDateTime.now()));
        return ResponseEntity.ok(response);
    }
}
