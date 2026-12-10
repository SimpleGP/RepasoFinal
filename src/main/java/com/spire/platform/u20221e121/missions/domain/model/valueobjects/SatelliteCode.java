package com.spire.platform.u20221e121.missions.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.UUID;

/**
 * Identifies a satellite using a client-supplied version 4 UUID.
 *
 * @param value required RFC 4122 variant, version 4 UUID
 * @author u20221e121
 */
@Embeddable
public record SatelliteCode(@NotNull @JdbcTypeCode(SqlTypes.VARCHAR) UUID value) {

    /**
     * Enforces the UUID version and variant for every construction path.
     *
     * @param value client-supplied UUID
     */
    public SatelliteCode {
        if (value == null || value.version() != 4 || value.variant() != 2) {
            throw new IllegalArgumentException("Satellite code must be a valid version 4 UUID.");
        }
    }

    /**
     * Converts the client's canonical UUID string without generating an identifier.
     *
     * @param value client-supplied string in the 8-4-4-4-12 UUID format
     */
    public SatelliteCode(String value) {
        this(parse(value));
    }

    private static UUID parse(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Satellite code must not be blank.");
        }
        try {
            UUID uuid = UUID.fromString(value);
            if (!uuid.toString().equalsIgnoreCase(value)) {
                throw new IllegalArgumentException("Noncanonical UUID format.");
            }
            return uuid;
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException("Satellite code must use the canonical UUID format.", exception);
        }
    }
}
