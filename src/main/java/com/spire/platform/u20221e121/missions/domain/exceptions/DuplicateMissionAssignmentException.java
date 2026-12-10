package com.spire.platform.u20221e121.missions.domain.exceptions;

/**
 * Indicates an existing mission for the same satellite and requested day.
 * @author u20221e121
 */
public class DuplicateMissionAssignmentException extends RuntimeException {
    /**
     * Creates the domain failure with an English explanation.
     */
    public DuplicateMissionAssignmentException() {
        super("A mission assignment already exists for this satellite on the requested day.");
    }
}
