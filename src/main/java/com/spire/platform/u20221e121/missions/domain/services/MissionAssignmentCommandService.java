package com.spire.platform.u20221e121.missions.domain.services;

import com.spire.platform.u20221e121.missions.domain.model.aggregates.MissionAssignment;
import com.spire.platform.u20221e121.missions.domain.model.commands.CreateMissionAssignmentCommand;

/**
 * Defines the mission registration use case.
 * @author u20221e121
 */
public interface MissionAssignmentCommandService {
    /**
     * Executes the domain operation using the supplied command or query.
     * @param command validated registration intent
     * @return the persisted mission including ID and auditing
     */
    MissionAssignment handle(CreateMissionAssignmentCommand command);
}
