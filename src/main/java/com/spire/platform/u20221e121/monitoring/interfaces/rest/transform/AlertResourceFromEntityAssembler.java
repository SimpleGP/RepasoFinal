package com.spire.platform.u20221e121.monitoring.interfaces.rest.transform;

import com.spire.platform.u20221e121.monitoring.domain.model.aggregates.Alert;
import com.spire.platform.u20221e121.monitoring.interfaces.rest.resources.AlertResource;

/**
 * Maps alert entities to the public API representation.
 * @author u20221e121
 */
public final class AlertResourceFromEntityAssembler {
    private AlertResourceFromEntityAssembler() { }

    /**
     * Maps the stored entity to its public response, including generated fields.
     * @param entity persisted alert
     * @return response with UUID String and all required timestamps
     */
    public static AlertResource toResourceFromEntity(Alert entity) {
        return new AlertResource(entity.getId(), entity.getSatelliteCode().value().toString(),
                entity.getAlertType(), entity.getRegisteredAt(), entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
