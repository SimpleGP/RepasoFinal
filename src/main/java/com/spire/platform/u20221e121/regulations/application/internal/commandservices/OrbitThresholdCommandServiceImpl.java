package com.spire.platform.u20221e121.regulations.application.internal.commandservices;

import com.spire.platform.u20221e121.regulations.domain.model.commands.SeedOrbitThresholdsCommand;
import com.spire.platform.u20221e121.regulations.domain.model.entities.OrbitThreshold;
import com.spire.platform.u20221e121.regulations.domain.services.OrbitThresholdCommandService;
import com.spire.platform.u20221e121.regulations.infrastructure.persistence.jpa.repositories.OrbitThresholdRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Registers missing defaults without duplicating thresholds on later startups.
 *
 * @author u20221e121
 */
@Service
public class OrbitThresholdCommandServiceImpl implements OrbitThresholdCommandService {

    private final OrbitThresholdRepository orbitThresholdRepository;

    /**
     * Creates the service with its persistence dependency.
     *
     * @param orbitThresholdRepository orbit threshold repository
     */
    public OrbitThresholdCommandServiceImpl(OrbitThresholdRepository orbitThresholdRepository) {
        this.orbitThresholdRepository = orbitThresholdRepository;
    }

    /**
     * Seeds LEO 300, MEO 450, and GEO 600 when their orbit classes are missing.
     * Existing configuration is preserved.
     *
     * @param command request to seed the default thresholds
     */
    @Override
    @Transactional
    public void handle(SeedOrbitThresholdsCommand command) {
        var defaults = List.of(
                new OrbitThreshold("LEO", 300),
                new OrbitThreshold("MEO", 450),
                new OrbitThreshold("GEO", 600));

        for (var threshold : defaults) {
            if (!orbitThresholdRepository.existsByOrbitClass(threshold.getOrbitClass())) {
                orbitThresholdRepository.save(threshold);
            }
        }
    }
}
