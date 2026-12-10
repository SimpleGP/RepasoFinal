package com.spire.platform.u20221e121.monitoring.interfaces.rest.resources;

import com.spire.platform.u20221e121.monitoring.domain.model.valueobjects.AlertType;
import java.time.LocalDateTime;

/** Public alert representation including registration time and auditing. @author u20221e121 */
public record AlertResource(Long id, String satelliteCode, AlertType alertType,
        LocalDateTime registeredAt, LocalDateTime createdAt, LocalDateTime updatedAt) {
}
