package com.spire.platform.u20221e121.missions.application.internal.outboundservices.acl;

import com.spire.platform.u20221e121.missions.domain.exceptions.UnknownOrbitClassException;
import com.spire.platform.u20221e121.regulations.interfaces.acl.RegulationsContextFacade;
import org.springframework.stereotype.Service;

/**
 * Adapts regulations' public contract to the missions context.
 * @author u20221e121
 */
@Service
public class ExternalOrbitThresholdService {
    private final RegulationsContextFacade regulationsContextFacade;

    /**
     * Creates ExternalOrbitThresholdService with its required dependencies.
     * @param regulationsContextFacade public regulations contract
     */
    public ExternalOrbitThresholdService(RegulationsContextFacade regulationsContextFacade) {
        this.regulationsContextFacade = regulationsContextFacade;
    }

    /**
     * Retrieves the configured threshold through the regulations facade.
     * @param orbitClass mission orbit class
     * @return configured maximum duration
     */
    public int fetchMaxSafeDuration(String orbitClass) {
        return regulationsContextFacade.fetchMaxSafeDurationByOrbitClass(orbitClass)
                .orElseThrow(UnknownOrbitClassException::new);
    }
}
