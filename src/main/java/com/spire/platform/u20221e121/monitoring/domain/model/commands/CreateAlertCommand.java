package com.spire.platform.u20221e121.monitoring.domain.model.commands;

import com.spire.platform.u20221e121.monitoring.domain.model.valueobjects.AlertType;

/**
 * Carries alert registration input; timestamps are generated internally.
 * @author u20221e121
 * @param satelliteCode satellite UUID string
 * @param alertType required alert type
 */
public record CreateAlertCommand(String satelliteCode, AlertType alertType) {
}
