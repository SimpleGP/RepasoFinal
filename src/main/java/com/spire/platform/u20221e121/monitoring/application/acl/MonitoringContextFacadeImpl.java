package com.spire.platform.u20221e121.monitoring.application.acl;

import com.spire.platform.u20221e121.monitoring.domain.model.commands.CreateAlertCommand;
import com.spire.platform.u20221e121.monitoring.domain.model.valueobjects.AlertType;
import com.spire.platform.u20221e121.monitoring.domain.services.AlertCommandService;
import com.spire.platform.u20221e121.monitoring.interfaces.acl.MonitoringContextFacade;
import org.springframework.stereotype.Service;

/**
 * Translates the public contract to monitoring's own command and type.
 * @author u20221e121
 */
@Service
public class MonitoringContextFacadeImpl implements MonitoringContextFacade {
    private final AlertCommandService commandService;
    /**
     * Creates MonitoringContextFacadeImpl with its required dependencies.
     * @param commandService monitoring registration use case
     */
    public MonitoringContextFacadeImpl(AlertCommandService commandService) {
        this.commandService = commandService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Long registerAlert(String satelliteCode, String alertType) {
        return commandService.handle(new CreateAlertCommand(satelliteCode, AlertType.valueOf(alertType))).getId();
    }
}
