package com.aegirxcare.aegirxcarerh.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/rh")
public class RhController {

    public record RhStatusResponse(String service, String status) {}

    public record RhHealthResponse(String status, String service) {}

    @GetMapping({"", "/"})
    public RhStatusResponse getStatus() {
        return new RhStatusResponse("rh", "ready");
    }

    @GetMapping("/health")
    public RhHealthResponse getHealth() {
        return new RhHealthResponse("UP", "rh");
    }
}