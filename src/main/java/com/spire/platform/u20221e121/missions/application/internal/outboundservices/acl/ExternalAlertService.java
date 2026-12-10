package com.spire.platform.u20221e121.missions.application.internal.outboundservices.acl;

import com.spire.platform.u20221e121.monitoring.interfaces.acl.MonitoringContextFacade;
import org.springframework.stereotype.Service;

/**
 * Translates mission underutilization into monitoring's public alert contract.
 * @author u20221e121
 */
@Service
public class ExternalAlertService {
    private final MonitoringContextFacade monitoringContextFacade;
    /**
     * Creates ExternalAlertService with its required dependencies.
     * @param monitoringContextFacade public monitoring contract
     */
    public ExternalAlertService(MonitoringContextFacade monitoringContextFacade) {
        this.monitoringContextFacade = monitoringContextFacade;
    }

    /**
     * Requests a SYSTEM_ERROR alert for an underutilized mission.
     * @param satelliteCode affected satellite UUID
     * @return generated alert ID
     */
    public Long registerUnderutilizationAlert(String satelliteCode) {
        return monitoringContextFacade.registerAlert(satelliteCode, "SYSTEM_ERROR");
    }
}
