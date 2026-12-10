package com.spire.platform.u20221e121.missions.interfaces.rest.transform;

import com.spire.platform.u20221e121.missions.domain.model.aggregates.MissionAssignment;
import com.spire.platform.u20221e121.missions.interfaces.rest.resources.MissionAssignmentResource;

/**
 * Maps a persisted mission to its public representation.
 * @author u20221e121
 */
public final class MissionAssignmentResourceFromEntityAssembler {
    private MissionAssignmentResourceFromEntityAssembler() { }

    /**
     * Maps the stored entity to its public response, including generated fields.
     * @param entity persisted mission
     * @return response with the UUID represented as a String
     */
    public static MissionAssignmentResource toResourceFromEntity(MissionAssignment entity) {
        return new MissionAssignmentResource(entity.getId(), entity.getSatelliteCode().value().toString(),
                entity.getOrbitClass(), entity.getEstimatedDuration(), entity.getStatus(), entity.getRequestedAt(),
                entity.getCreatedAt(), entity.getUpdatedAt());
    }
}
