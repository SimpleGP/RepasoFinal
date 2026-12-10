package com.spire.platform.u20221e121.missions.interfaces.rest.resources;

import com.spire.platform.u20221e121.missions.domain.model.valueobjects.MissionAssignmentStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

/** Immutable registration request; generated fields are not accepted. @author u20221e121 */
public record CreateMissionAssignmentResource(
        @NotBlank(message = "Satellite code is required.") String satelliteCode,
        @NotBlank(message = "Orbit class is required.") String orbitClass,
        @NotNull(message = "Estimated duration is required.")
        @Positive(message = "Estimated duration must be positive.") Integer estimatedDuration,
        @NotNull(message = "Status is required.") MissionAssignmentStatus status,
        @NotNull(message = "Requested at is required.")
        @PastOrPresent(message = "Requested at must not be in the future.") LocalDateTime requestedAt) {
}
