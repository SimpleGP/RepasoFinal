package com.spire.platform.u20221e121.regulations.application.internal.eventhandlers;

import com.spire.platform.u20221e121.regulations.domain.model.commands.SeedOrbitThresholdsCommand;
import com.spire.platform.u20221e121.regulations.domain.services.OrbitThresholdCommandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Requests default threshold seeding when the application is ready.
 *
 * @author u20221e121
 */
@Service
public class ApplicationReadyEventHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);
    private final OrbitThresholdCommandService orbitThresholdCommandService;

    /**
     * Creates the handler with the threshold write service.
     *
     * @param orbitThresholdCommandService service that seeds the default thresholds
     */
    public ApplicationReadyEventHandler(OrbitThresholdCommandService orbitThresholdCommandService) {
        this.orbitThresholdCommandService = orbitThresholdCommandService;
    }

    /**
     * Ensures the default orbit classes are registered after startup.
     *
     * @param event Spring Boot readiness event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        LOGGER.info("Verifying default orbit thresholds for {}", event.getApplicationContext().getId());
        orbitThresholdCommandService.handle(new SeedOrbitThresholdsCommand());
        LOGGER.info("Default orbit thresholds verified.");
    }
}
