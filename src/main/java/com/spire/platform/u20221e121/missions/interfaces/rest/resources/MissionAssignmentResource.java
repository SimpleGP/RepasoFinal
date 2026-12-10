package com.spire.platform.u20221e121.missions.interfaces.rest.resources;

import com.spire.platform.u20221e121.missions.domain.model.valueobjects.MissionAssignmentStatus;
import java.time.LocalDateTime;

/**
 * Public mission representation including system-generated identity and auditing.
 * @author u20221e121
 * @param id generated primary key
 * @param satelliteCode satellite UUID string
 * @param orbitClass mission orbit class
 * @param estimatedDuration estimated duration
 * @param status mission state
 * @param requestedAt client request timestamp
 * @param createdAt automatic creation timestamp
 * @param updatedAt automatic modification timestamp
 */
public record MissionAssignmentResource(Long id, String satelliteCode, String orbitClass,
        Integer estimatedDuration, MissionAssignmentStatus status, LocalDateTime requestedAt,
        LocalDateTime createdAt, LocalDateTime updatedAt) {
}
