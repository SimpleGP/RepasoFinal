package com.spire.platform.u20221e121.missions.domain.model.commands;

import com.spire.platform.u20221e121.missions.domain.model.valueobjects.MissionAssignmentStatus;

import java.time.LocalDateTime;

/**
 * Carries the immutable input for mission registration. The aggregate validates it.
 * Generated identifiers and auditing timestamps are excluded from this command.
 *
 * @param satelliteCode client-supplied version 4 UUID string
 * @param orbitClass required orbit class
 * @param estimatedDuration required positive estimated duration
 * @param status required mission state
 * @param requestedAt required request timestamp, which must not be in the future
 * @author u20221e121
 */
public record CreateMissionAssignmentCommand(
        String satelliteCode,
        String orbitClass,
        Integer estimatedDuration,
        MissionAssignmentStatus status,
        LocalDateTime requestedAt) {
}
