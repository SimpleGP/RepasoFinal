package com.spire.platform.u20221e121.missions.domain.model.aggregates;

import com.spire.platform.u20221e121.missions.domain.model.commands.CreateMissionAssignmentCommand;
import com.spire.platform.u20221e121.missions.domain.model.events.OrbitWindowUnderutilizedEvent;
import com.spire.platform.u20221e121.missions.domain.model.valueobjects.MissionAssignmentStatus;
import com.spire.platform.u20221e121.shared.domain.model.valueobjects.SatelliteCode;
import com.spire.platform.u20221e121.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.LocalDate;

/**
 * Represents a mission assignment and protects its locally verifiable invariants.
 * Cross-record and cross-context rules are coordinated by the application layer.
 *
 * @author u20221e121
 */
@Getter
@Entity
@Table(uniqueConstraints = @UniqueConstraint(name = "uk_mission_satellite_requested_day",
        columnNames = {"satellite_code", "requested_day"}))
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MissionAssignment extends AuditableAbstractAggregateRoot<MissionAssignment> {

    @Valid
    @NotNull
    @Embedded
    @AttributeOverride(name = "value", column = @Column(name = "satellite_code", nullable = false, length = 36))
    private SatelliteCode satelliteCode;

    @NotBlank
    @Column(nullable = false)
    private String orbitClass;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer estimatedDuration;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MissionAssignmentStatus status;

    @NotNull
    @PastOrPresent
    @Column(nullable = false)
    private LocalDateTime requestedAt;

    // Internal database-generated key; never accepted from or exposed to API clients.
    @Column(name = "requested_day", insertable = false, updatable = false,
            columnDefinition = "date GENERATED ALWAYS AS (DATE(requested_at)) STORED")
    private LocalDate requestedDay;

    /**
     * Creates a valid mission from registration input without generating its satellite code.
     *
     * @param command registration input; ID and auditing fields are generated on persistence
     */
    public MissionAssignment(CreateMissionAssignmentCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("Mission assignment command must not be null.");
        }
        if (command.orbitClass() == null || command.orbitClass().isBlank()) {
            throw new IllegalArgumentException("Orbit class must not be blank.");
        }
        if (command.estimatedDuration() == null || command.estimatedDuration() <= 0) {
            throw new IllegalArgumentException("Estimated duration must be positive.");
        }
        if (command.status() == null) {
            throw new IllegalArgumentException("Mission assignment status must not be null.");
        }
        if (command.requestedAt() == null || command.requestedAt().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Requested at must be present and must not be in the future.");
        }
        this.satelliteCode = new SatelliteCode(command.satelliteCode());
        this.orbitClass = command.orbitClass();
        this.estimatedDuration = command.estimatedDuration();
        this.status = command.status();
        this.requestedAt = command.requestedAt();
    }

    /**
     * Registers an event only when the duration is strictly below twenty percent.
     * The mission status is preserved, and no rejection rule is inferred.
     *
     * @param maxSafeDuration positive threshold supplied through regulations' ACL
     */
    public void evaluateOrbitWindow(int maxSafeDuration) {
        if (maxSafeDuration <= 0) {
            throw new IllegalArgumentException("Maximum safe duration must be positive.");
        }
        if ((long) estimatedDuration * 5 < maxSafeDuration) {
            addDomainEvent(new OrbitWindowUnderutilizedEvent(satelliteCode.value().toString(),
                    orbitClass, estimatedDuration, maxSafeDuration));
        }
    }
}
