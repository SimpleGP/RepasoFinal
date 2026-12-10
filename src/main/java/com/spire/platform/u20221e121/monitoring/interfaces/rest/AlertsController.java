package com.spire.platform.u20221e121.monitoring.interfaces.rest;

import com.spire.platform.u20221e121.monitoring.domain.model.queries.GetAllAlertsQuery;
import com.spire.platform.u20221e121.monitoring.domain.services.AlertQueryService;
import com.spire.platform.u20221e121.monitoring.interfaces.rest.resources.AlertResource;
import com.spire.platform.u20221e121.monitoring.interfaces.rest.transform.AlertResourceFromEntityAssembler;
import com.spire.platform.u20221e121.shared.interfaces.rest.resources.ErrorResource;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

/**
 * Exposes only the requested all-alerts query.
 * @author u20221e121
 */
@RestController
@RequestMapping(value = "/api/v1/alerts", produces = "application/json")
@Tag(name = "Alerts", description = "Stored satellite alert queries")
public class AlertsController {
    private final AlertQueryService queryService;
    /**
     * Creates AlertsController with its required dependencies.
     * @param queryService alert retrieval use case
     */
    public AlertsController(AlertQueryService queryService) {
        this.queryService = queryService;
    }

    /**
     * Executes the operation using the documented inputs.
     * @return all stored alerts including auditing, or an empty JSON array
     */
    @GetMapping
    @Operation(summary = "Get all alerts", description = "Returns every stored alert, including registration and audit timestamps.")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "All alerts, or an empty array when none are stored"),
            @ApiResponse(responseCode = "500", description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class)))})
    public ResponseEntity<List<AlertResource>> getAll() {
        var resources = queryService.handle(new GetAllAlertsQuery()).stream()
                .map(AlertResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(resources);
    }
}
