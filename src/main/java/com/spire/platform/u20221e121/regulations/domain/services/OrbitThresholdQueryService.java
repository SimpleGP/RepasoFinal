package com.spire.platform.u20221e121.regulations.domain.services;

import com.spire.platform.u20221e121.regulations.domain.model.entities.OrbitThreshold;
import com.spire.platform.u20221e121.regulations.domain.model.queries.GetOrbitThresholdByOrbitClassQuery;

import java.util.Optional;

/**
 * Defines read operations for orbit thresholds.
 *
 * @author u20221e121
 */
public interface OrbitThresholdQueryService {

    /**
     * Looks up the threshold belonging to the requested orbit class.
     *
     * @param query orbit class lookup
     * @return matching threshold, or empty when the class is not registered
     */
    Optional<OrbitThreshold> handle(GetOrbitThresholdByOrbitClassQuery query);
}
