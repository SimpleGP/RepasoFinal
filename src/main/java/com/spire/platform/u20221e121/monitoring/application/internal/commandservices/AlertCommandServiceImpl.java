package com.spire.platform.u20221e121.monitoring.application.internal.commandservices;

import com.spire.platform.u20221e121.monitoring.domain.model.aggregates.Alert;
import com.spire.platform.u20221e121.monitoring.domain.model.commands.CreateAlertCommand;
import com.spire.platform.u20221e121.monitoring.domain.services.AlertCommandService;
import com.spire.platform.u20221e121.monitoring.infrastructure.persistence.jpa.repositories.AlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Registers alerts within the caller's transaction when one already exists.
 * @author u20221e121
 */
@Service
public class AlertCommandServiceImpl implements AlertCommandService {
    private final AlertRepository repository;
    /**
     * Creates AlertCommandServiceImpl with its required dependencies.
     * @param repository alert persistence repository
     */
    public AlertCommandServiceImpl(AlertRepository repository) {
        this.repository = repository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Alert handle(CreateAlertCommand command) {
        return repository.saveAndFlush(new Alert(command));
    }
}
