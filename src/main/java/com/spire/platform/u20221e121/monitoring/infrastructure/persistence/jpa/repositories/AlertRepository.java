package com.spire.platform.u20221e121.monitoring.infrastructure.persistence.jpa.repositories;

import com.spire.platform.u20221e121.monitoring.domain.model.aggregates.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Persists alerts and retrieves the complete list in stable ID order.
 * @author u20221e121
 */
@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    /**
     * Retrieves every stored alert in ascending identity order.
     * @return every stored alert in ascending ID order
     */
    List<Alert> findAllByOrderByIdAsc();
}
