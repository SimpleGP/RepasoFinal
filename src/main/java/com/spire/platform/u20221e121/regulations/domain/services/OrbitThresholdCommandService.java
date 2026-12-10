package com.spire.platform.u20221e121.regulations.domain.services;

import com.spire.platform.u20221e121.regulations.domain.model.commands.SeedOrbitThresholdsCommand;

/**
 * Defines write operations for orbit threshold configuration.
 *
 * @author u20221e121
 */
public interface OrbitThresholdCommandService {

    /**
     * Creates the default thresholds that are not already registered.
     *
     * @param command request to seed the default thresholds
     */
    void handle(SeedOrbitThresholdsCommand command);
}
