package com.spire.platform.u20221e121.regulations.infrastructure.persistence.jpa.repositories;

import com.spire.platform.u20221e121.regulations.domain.model.entities.OrbitThreshold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Persists orbit thresholds through Spring Data JPA.
 *
 * @author u20221e121
 */
@Repository
public interface OrbitThresholdRepository extends JpaRepository<OrbitThreshold, Long> {

    /**
     * Checks whether a threshold is already configured for an orbit class.
     *
     * @param orbitClass orbit class to check
     * @return true when a threshold already exists
     */
    boolean existsByOrbitClass(String orbitClass);

    /**
     * Finds the configured threshold for one orbit class.
     *
     * @param orbitClass orbit class to look up
     * @return matching threshold, or empty when not found
     */
    Optional<OrbitThreshold> findByOrbitClass(String orbitClass);
}
