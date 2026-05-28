package com.smart_caresync_system.patient_service.controller;

import com.smart_caresync_system.patient_service.constant.RestApiPath;
import com.smart_caresync_system.patient_service.dto.PatientRequest;
import com.smart_caresync_system.patient_service.dto.PatientResponse;
import com.smart_caresync_system.patient_service.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Patient Controller", description = " APIs for managing patients")
@RequestMapping(RestApiPath.PATIENTS)
public interface PatientController {

    @Operation(summary = "Create a new patient",
                description ="Creates a patient with ACTIVE status.\n" +
                        "SSN must be unique across the system." )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Patient created successfully"),
            @ApiResponse(responseCode = "409", description = "Patient already exists",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid Request")
    })
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    ResponseEntity<PatientResponse> createPatient(@Valid @RequestBody PatientRequest patientRequest);


    @Operation(summary = "Get Patient by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient found"),
            @ApiResponse(responseCode = "404", description = "Patient not found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
    })
    @GetMapping(RestApiPath.PATIENT_BY_ID)
    ResponseEntity<PatientResponse> getPatientById(
            @Parameter(description = "Patient ID")
            @PathVariable Long patientId);


    @Operation(summary = "Get Patient by SSN")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Patient found"),
            @ApiResponse(responseCode = "404", description = "Patient not found",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
    })
    @GetMapping(RestApiPath.PATIENT_BY_SSN)
    ResponseEntity<PatientResponse> getPatientBySsn(
            @Parameter(description = "Patient SSN")
            @PathVariable String patientSsn);


    @Operation(summary = "Deactivate patient (soft delete)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Patient deactivated"),
            @ApiResponse(responseCode = "404", description = "Patient not found"),
            @ApiResponse(responseCode = "409", description = "Patient already inactive",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponse.class))),
    })
    @DeleteMapping(RestApiPath.PATIENT_BY_ID)
    ResponseEntity<Void> deletePatientById(
            @Parameter(description = "Patient ID")
            @PathVariable Long patientId);


    @Operation(summary = "Get all patients with pagination")
    @GetMapping
    ResponseEntity<List<PatientResponse>> getAllPatients(
            @Parameter(description = "Page number")
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size);

    @PutMapping(RestApiPath.PATIENT_BY_ID)
    ResponseEntity<PatientResponse> updatePatientById(@Valid @RequestBody PatientRequest patientRequest, @PathVariable Long patientId);
}
