package com.spire.platform.u20221e121.missions.domain.exceptions;

/** Indicates that no threshold is configured for an orbit class. @author u20221e121 */
public class UnknownOrbitClassException extends RuntimeException {
    public UnknownOrbitClassException() {
        super("Orbit class is not registered.");
    }
}
