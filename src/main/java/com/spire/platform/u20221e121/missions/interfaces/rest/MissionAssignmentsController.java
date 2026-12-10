package com.spire.platform.u20221e121.missions.interfaces.rest;

import com.spire.platform.u20221e121.missions.domain.services.MissionAssignmentCommandService;
import com.spire.platform.u20221e121.missions.interfaces.rest.resources.CreateMissionAssignmentResource;
import com.spire.platform.u20221e121.missions.interfaces.rest.resources.MissionAssignmentResource;
import com.spire.platform.u20221e121.missions.interfaces.rest.transform.CreateMissionAssignmentCommandFromResourceAssembler;
import com.spire.platform.u20221e121.missions.interfaces.rest.transform.MissionAssignmentResourceFromEntityAssembler;
import com.spire.platform.u20221e121.shared.interfaces.rest.resources.ErrorResource;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * Exposes the single requested mission registration operation.
 * @author u20221e121
 */
@RestController
@RequestMapping(value = "/api/v1/mission-assignments", produces = "application/json")
@Tag(name = "Mission assignments", description = "Mission registration operations")
public class MissionAssignmentsController {
    private final MissionAssignmentCommandService commandService;

    /**
     * Creates MissionAssignmentsController with its required dependencies.
     * @param commandService mission registration use case
     */
    public MissionAssignmentsController(MissionAssignmentCommandService commandService) {
        this.commandService = commandService;
    }

    /**
     * Executes the operation using the documented inputs.
     * @param resource registration input
     * @return the created mission, including identity and auditing
     */
    @PostMapping(consumes = "application/json")
    @Operation(summary = "Register a mission assignment",
            description = "Registers one satellite mission per requested calendar day. Satellite code must be a client-supplied version 4 UUID.")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Mission registered"),
            @ApiResponse(responseCode = "400", description = "Invalid input or unknown orbit class",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "409", description = "Satellite already has a mission on the requested day",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected server error",
                    content = @Content(schema = @Schema(implementation = ErrorResource.class)))})
    public ResponseEntity<MissionAssignmentResource> create(@Valid @RequestBody CreateMissionAssignmentResource resource) {
        var command = CreateMissionAssignmentCommandFromResourceAssembler.toCommandFromResource(resource);
        var mission = commandService.handle(command);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MissionAssignmentResourceFromEntityAssembler.toResourceFromEntity(mission));
    }
}
