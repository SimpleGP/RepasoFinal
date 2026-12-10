package com.spire.platform.u20221e121.missions.domain.model.events;

/**
 * Describes a registered mission below twenty percent of its orbit threshold.
 * @author u20221e121
 * @param satelliteCode affected satellite UUID
 * @param orbitClass mission orbit class
 * @param estimatedDuration task duration
 * @param maxSafeDuration configured threshold
 */
public record OrbitWindowUnderutilizedEvent(String satelliteCode, String orbitClass,
        Integer estimatedDuration, Integer maxSafeDuration) {
}
