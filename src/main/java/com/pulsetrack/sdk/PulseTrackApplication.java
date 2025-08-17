package com.pulsetrack.sdk;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class PulseTrackApplication {

    public static void main(String[] args) {
        SpringApplication.run(PulseTrackApplication.class, args);
    }

}
