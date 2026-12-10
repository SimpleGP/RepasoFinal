package com.spire.platform.u20221e121.regulations.domain.model.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * Defines the maximum safe task duration for an orbit class.
 *
 * @author u20221e121
 */
@Getter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class OrbitThreshold {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, unique = true)
    private String orbitClass;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer maxSafeDuration;

    /**
     * Creates a threshold with a required orbit class and positive duration.
     *
     * @param orbitClass orbit class whose threshold is being defined
     * @param maxSafeDuration maximum safe duration for that class
     */
    public OrbitThreshold(String orbitClass, Integer maxSafeDuration) {
        if (orbitClass == null || orbitClass.isBlank()) {
            throw new IllegalArgumentException("Orbit class must not be blank.");
        }
        if (maxSafeDuration == null || maxSafeDuration <= 0) {
            throw new IllegalArgumentException("Maximum safe duration must be positive.");
        }
        this.orbitClass = orbitClass;
        this.maxSafeDuration = maxSafeDuration;
    }
}
