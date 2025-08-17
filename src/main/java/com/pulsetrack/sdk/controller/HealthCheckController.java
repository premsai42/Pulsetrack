package com.pulsetrack.sdk.controller;

import com.pulsetrack.sdk.service.HealthCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthCheckController {

    @Autowired
    private HealthCheckService healthCheckService;

    @PostMapping("/check")
    public void checkWebsite(@RequestBody String url) {
        healthCheckService.checkWebsite(url);
    }
}
