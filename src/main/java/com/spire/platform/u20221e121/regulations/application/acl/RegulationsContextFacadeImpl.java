package com.spire.platform.u20221e121.regulations.application.acl;

import com.spire.platform.u20221e121.regulations.domain.model.queries.GetOrbitThresholdByOrbitClassQuery;
import com.spire.platform.u20221e121.regulations.domain.services.OrbitThresholdQueryService;
import com.spire.platform.u20221e121.regulations.interfaces.acl.RegulationsContextFacade;
import org.springframework.stereotype.Service;
import java.util.Optional;

/**
 * Exposes threshold values without leaking persistence entities.
 * @author u20221e121
 */
@Service
public class RegulationsContextFacadeImpl implements RegulationsContextFacade {
    private final OrbitThresholdQueryService queryService;

    /**
     * Creates RegulationsContextFacadeImpl with its required dependencies.
     * @param queryService threshold read service
     */
    public RegulationsContextFacadeImpl(OrbitThresholdQueryService queryService) {
        this.queryService = queryService;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Integer> fetchMaxSafeDurationByOrbitClass(String orbitClass) {
        return queryService.handle(new GetOrbitThresholdByOrbitClassQuery(orbitClass))
                .map(threshold -> threshold.getMaxSafeDuration());
    }
}
