package com.spire.platform.u20221e121.missions.interfaces.rest.transform;

import com.spire.platform.u20221e121.missions.domain.model.commands.CreateMissionAssignmentCommand;
import com.spire.platform.u20221e121.missions.interfaces.rest.resources.CreateMissionAssignmentResource;

/**
 * Maps the public request to an immutable domain command.
 * @author u20221e121
 */
public final class CreateMissionAssignmentCommandFromResourceAssembler {
    private CreateMissionAssignmentCommandFromResourceAssembler() { }

    /**
     * Maps the REST request to its immutable domain command.
     * @param resource registration input
     * @return domain command without generated fields
     */
    public static CreateMissionAssignmentCommand toCommandFromResource(CreateMissionAssignmentResource resource) {
        return new CreateMissionAssignmentCommand(resource.satelliteCode(), resource.orbitClass(),
                resource.estimatedDuration(), resource.status(), resource.requestedAt());
    }
}
