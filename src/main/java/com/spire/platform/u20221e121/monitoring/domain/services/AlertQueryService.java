package com.spire.platform.u20221e121.monitoring.domain.services;

import com.spire.platform.u20221e121.monitoring.domain.model.aggregates.Alert;
import com.spire.platform.u20221e121.monitoring.domain.model.queries.GetAllAlertsQuery;
import java.util.List;

/** Defines alert retrieval operations. @author u20221e121 */
public interface AlertQueryService {
    /** @param query all-alerts request @return every alert, or an empty list */
    List<Alert> handle(GetAllAlertsQuery query);
}
