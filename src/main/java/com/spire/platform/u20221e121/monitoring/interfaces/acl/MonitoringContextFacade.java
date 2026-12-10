package com.spire.platform.u20221e121.monitoring.interfaces.acl;

/**
 * Public alert registration contract for other bounded contexts.
 * @author u20221e121
 */
public interface MonitoringContextFacade {
    /**
     * Registers an alert through the monitoring use case and returns its identity.
     * @param satelliteCode satellite UUID string
     * @param alertType type name
     * @return generated alert ID
     */
    Long registerAlert(String satelliteCode, String alertType);
}
