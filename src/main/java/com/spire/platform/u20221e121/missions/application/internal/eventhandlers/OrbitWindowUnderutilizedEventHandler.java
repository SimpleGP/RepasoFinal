package com.spire.platform.u20221e121.missions.application.internal.eventhandlers;

import com.spire.platform.u20221e121.missions.application.internal.outboundservices.acl.ExternalAlertService;
import com.spire.platform.u20221e121.missions.domain.model.events.OrbitWindowUnderutilizedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

/**
 * Handles the mission event synchronously within the registration transaction.
 * @author u20221e121
 */
@Service
public class OrbitWindowUnderutilizedEventHandler {
    private final ExternalAlertService externalAlertService;
    /**
     * Creates OrbitWindowUnderutilizedEventHandler with its required dependencies.
     * @param externalAlertService outbound monitoring ACL
     */
    public OrbitWindowUnderutilizedEventHandler(ExternalAlertService externalAlertService) {
        this.externalAlertService = externalAlertService;
    }

    /**
     * Handles the domain event through the outbound monitoring ACL.
     * @param event underutilized orbit window registered by the mission aggregate
     */
    @EventListener
    public void on(OrbitWindowUnderutilizedEvent event) {
        externalAlertService.registerUnderutilizationAlert(event.satelliteCode());
    }
}
