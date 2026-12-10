package com.spire.platform.u20221e121.monitoring.domain.services;

import com.spire.platform.u20221e121.monitoring.domain.model.aggregates.Alert;
import com.spire.platform.u20221e121.monitoring.domain.model.commands.CreateAlertCommand;

/**
 * Defines alert registration operations.
 * @author u20221e121
 */
public interface AlertCommandService {
    /**
     * Executes the domain operation using the supplied command or query.
     * @param command alert creation input
     * @return persisted alert including generated fields
     */
    Alert handle(CreateAlertCommand command);
}
