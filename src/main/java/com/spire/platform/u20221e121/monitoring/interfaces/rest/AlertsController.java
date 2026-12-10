package com.spire.platform.u20221e121.monitoring.interfaces.rest;

import com.spire.platform.u20221e121.monitoring.domain.model.queries.GetAllAlertsQuery;
import com.spire.platform.u20221e121.monitoring.domain.services.AlertQueryService;
import com.spire.platform.u20221e121.monitoring.interfaces.rest.resources.AlertResource;
import com.spire.platform.u20221e121.monitoring.interfaces.rest.transform.AlertResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/** Exposes only the requested all-alerts query. @author u20221e121 */
@RestController
@RequestMapping(value = "/api/v1/alerts", produces = "application/json")
@Tag(name = "Alerts", description = "Stored satellite alert queries")
public class AlertsController {
    private final AlertQueryService queryService;
    public AlertsController(AlertQueryService queryService) { this.queryService = queryService; }

    /** @return all stored alerts including auditing, or an empty JSON array */
    @GetMapping
    @Operation(summary = "Get all alerts", description = "Returns every stored alert, including registration and audit timestamps.")
    @ApiResponse(responseCode = "200", description = "All alerts, or an empty array when none are stored")
    public ResponseEntity<List<AlertResource>> getAll() {
        var resources = queryService.handle(new GetAllAlertsQuery()).stream()
                .map(AlertResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(resources);
    }
}
