package com.spire.platform.u20221e121.monitoring.application.internal.queryservices;

import com.spire.platform.u20221e121.monitoring.domain.model.aggregates.Alert;
import com.spire.platform.u20221e121.monitoring.domain.model.queries.GetAllAlertsQuery;
import com.spire.platform.u20221e121.monitoring.domain.services.AlertQueryService;
import com.spire.platform.u20221e121.monitoring.infrastructure.persistence.jpa.repositories.AlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

/** Reads alerts without modifying their timestamps. @author u20221e121 */
@Service
public class AlertQueryServiceImpl implements AlertQueryService {
    private final AlertRepository repository;
    public AlertQueryServiceImpl(AlertRepository repository) { this.repository = repository; }

    @Override
    @Transactional(readOnly = true)
    public List<Alert> handle(GetAllAlertsQuery query) {
        return repository.findAllByOrderByIdAsc();
    }
}
