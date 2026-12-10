package com.spire.platform.u20221e121.regulations.domain.model.queries;

/**
 * Requests the threshold associated with one orbit class.
 *
 * @param orbitClass required orbit class to look up
 * @author u20221e121
 */
public record GetOrbitThresholdByOrbitClassQuery(String orbitClass) {

    /**
     * Rejects queries without an orbit class.
     *
     * @param orbitClass orbit class to look up
     */
    public GetOrbitThresholdByOrbitClassQuery {
        if (orbitClass == null || orbitClass.isBlank()) {
            throw new IllegalArgumentException("Orbit class must not be blank.");
        }
    }
}
