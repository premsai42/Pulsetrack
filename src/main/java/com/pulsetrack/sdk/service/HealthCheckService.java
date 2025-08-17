package com.pulsetrack.sdk.service;

import com.pulsetrack.sdk.model.HealthCheckResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
public class HealthCheckService {

    private static final Logger logger = LoggerFactory.getLogger(HealthCheckService.class);

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Asynchronously checks the status of a given website URL.
     * It performs an HTTP GET request and sends the result (UP or DOWN)
     * to a WebSocket topic for real-time updates on the dashboard.
     * The @Async annotation ensures this runs in a separate thread
     * to avoid blocking the main application.
     *
     * @param url The website URL to check.
     */
    @Async
    public void checkWebsite(String url) {
        String fullUrl = url;
        if (!fullUrl.toLowerCase().startsWith("http://") && !fullUrl.toLowerCase().startsWith("https://")) {
            fullUrl = "https://" + fullUrl;
        }

        logger.info("Checking website: {}", fullUrl);
        try {
            // --- FIX ---
            // Create headers and set a common User-Agent to avoid being blocked.
            HttpHeaders headers = new HttpHeaders();
            headers.set("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/58.0.3029.110 Safari/537.36");
            HttpEntity<String> entity = new HttpEntity<>(headers);

            // Use exchange() to send the request with custom headers.
            restTemplate.exchange(fullUrl, HttpMethod.GET, entity, String.class);
            // --- END FIX ---

            HealthCheckResult result = new HealthCheckResult(url, "UP", LocalDateTime.now());
            messagingTemplate.convertAndSend("/topic/health", result);
        } catch (Exception e) {
            logger.error("Error checking website: {}. Reason: {}", fullUrl, e.getMessage());
            HealthCheckResult result = new HealthCheckResult(url, "DOWN", LocalDateTime.now());
            messagingTemplate.convertAndSend("/topic/health", result);
        }
    }
}
