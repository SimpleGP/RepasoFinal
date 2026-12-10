package com.spire.platform.u20221e121.missions.interfaces.rest.resources;

import com.spire.platform.u20221e121.missions.domain.model.valueobjects.MissionAssignmentStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

/**
 * Immutable registration request; generated fields are not accepted.
 * @author u20221e121
 * @param satelliteCode client-supplied version 4 UUID
 * @param orbitClass registered orbit class
 * @param estimatedDuration positive task duration
 * @param status required mission state
 * @param requestedAt request timestamp, not in the future
 */
public record CreateMissionAssignmentResource(
        @Schema(example = "02c0ff08-e261-4e12-a602-5ad0eac4d801")
        @NotBlank(message = "Satellite code is required.") String satelliteCode,
        @Schema(example = "LEO") @NotBlank(message = "Orbit class is required.") String orbitClass,
        @NotNull(message = "Estimated duration is required.")
        @Schema(example = "59") @Positive(message = "Estimated duration must be positive.") Integer estimatedDuration,
        @Schema(example = "SCHEDULED") @NotNull(message = "Status is required.") MissionAssignmentStatus status,
        @NotNull(message = "Requested at is required.")
        @Schema(example = "2025-12-01T10:00:00")
        @PastOrPresent(message = "Requested at must not be in the future.") LocalDateTime requestedAt) {
}
