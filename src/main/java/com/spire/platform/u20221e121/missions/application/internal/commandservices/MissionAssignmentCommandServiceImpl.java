package com.spire.platform.u20221e121.missions.application.internal.commandservices;

import com.spire.platform.u20221e121.missions.application.internal.outboundservices.acl.ExternalOrbitThresholdService;
import com.spire.platform.u20221e121.missions.domain.exceptions.DuplicateMissionAssignmentException;
import com.spire.platform.u20221e121.missions.domain.model.aggregates.MissionAssignment;
import com.spire.platform.u20221e121.missions.domain.model.commands.CreateMissionAssignmentCommand;
import com.spire.platform.u20221e121.missions.domain.services.MissionAssignmentCommandService;
import com.spire.platform.u20221e121.missions.infrastructure.persistence.jpa.repositories.MissionAssignmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Coordinates local rules, external thresholds, and persistence in one transaction.
 * @author u20221e121
 */
@Service
public class MissionAssignmentCommandServiceImpl implements MissionAssignmentCommandService {
    private final MissionAssignmentRepository repository;
    private final ExternalOrbitThresholdService thresholdService;

    /**
     * Creates MissionAssignmentCommandServiceImpl with its required dependencies.
     * @param repository mission persistence
     * @param thresholdService regulations ACL adapter
     */
    public MissionAssignmentCommandServiceImpl(MissionAssignmentRepository repository,
                                               ExternalOrbitThresholdService thresholdService) {
        this.repository = repository;
        this.thresholdService = thresholdService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public MissionAssignment handle(CreateMissionAssignmentCommand command) {
        var mission = new MissionAssignment(command);
        int maxSafeDuration = thresholdService.fetchMaxSafeDuration(mission.getOrbitClass());
        if (repository.existsBySatelliteCode_ValueAndRequestedDay(
                mission.getSatelliteCode().value(), mission.getRequestedAt().toLocalDate())) {
            throw new DuplicateMissionAssignmentException();
        }
        mission.evaluateOrbitWindow(maxSafeDuration);
        return repository.saveAndFlush(mission);
    }
}
