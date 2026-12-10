package com.spire.platform.u20221e121.missions.interfaces.rest.resources;

import com.spire.platform.u20221e121.missions.domain.model.valueobjects.MissionAssignmentStatus;
import java.time.LocalDateTime;

/** Public mission representation including system-generated identity and auditing. @author u20221e121 */
public record MissionAssignmentResource(Long id, String satelliteCode, String orbitClass,
        Integer estimatedDuration, MissionAssignmentStatus status, LocalDateTime requestedAt,
        LocalDateTime createdAt, LocalDateTime updatedAt) {
}
