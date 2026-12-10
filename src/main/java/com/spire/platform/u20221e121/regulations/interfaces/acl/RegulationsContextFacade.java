package com.spire.platform.u20221e121.regulations.interfaces.acl;

import java.util.Optional;

/**
 * Public threshold lookup contract for other bounded contexts.
 * @author u20221e121
 */
public interface RegulationsContextFacade {
    /**
     * Retrieves the configured threshold for an orbit class.
     * @param orbitClass requested orbit class
     * @return configured duration, or empty if unknown
     */
    Optional<Integer> fetchMaxSafeDurationByOrbitClass(String orbitClass);
}
