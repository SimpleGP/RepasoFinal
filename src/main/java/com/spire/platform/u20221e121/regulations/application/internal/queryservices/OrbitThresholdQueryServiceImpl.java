package com.spire.platform.u20221e121.regulations.application.internal.queryservices;

import com.spire.platform.u20221e121.regulations.domain.model.entities.OrbitThreshold;
import com.spire.platform.u20221e121.regulations.domain.model.queries.GetOrbitThresholdByOrbitClassQuery;
import com.spire.platform.u20221e121.regulations.domain.services.OrbitThresholdQueryService;
import com.spire.platform.u20221e121.regulations.infrastructure.persistence.jpa.repositories.OrbitThresholdRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Retrieves orbit thresholds without modifying configuration.
 *
 * @author u20221e121
 */
@Service
public class OrbitThresholdQueryServiceImpl implements OrbitThresholdQueryService {

    private final OrbitThresholdRepository orbitThresholdRepository;

    /**
     * Creates the service with its persistence dependency.
     *
     * @param orbitThresholdRepository orbit threshold repository
     */
    public OrbitThresholdQueryServiceImpl(OrbitThresholdRepository orbitThresholdRepository) {
        this.orbitThresholdRepository = orbitThresholdRepository;
    }

    /**
     * Reads the threshold configured for the requested orbit class.
     *
     * @param query orbit class lookup
     * @return matching threshold, or empty when the class is unknown
     */
    @Override
    @Transactional(readOnly = true)
    public Optional<OrbitThreshold> handle(GetOrbitThresholdByOrbitClassQuery query) {
        return orbitThresholdRepository.findByOrbitClass(query.orbitClass());
    }
}
