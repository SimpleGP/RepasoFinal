package com.spire.platform.u20221e121.missions.infrastructure.persistence.jpa.repositories;

import com.spire.platform.u20221e121.missions.domain.model.aggregates.MissionAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.UUID;

/**
 * Persists missions and checks satellite/day duplicates.
 * @author u20221e121
 */
@Repository
public interface MissionAssignmentRepository extends JpaRepository<MissionAssignment, Long> {
    /**
     * Checks whether the satellite already has a mission on the requested calendar day.
     * @param value satellite UUID
     * @param requestedDay calendar day of requestedAt
     * @return whether a mission exists
     */
    boolean existsBySatelliteCode_ValueAndRequestedDay(UUID value, LocalDate requestedDay);
}
