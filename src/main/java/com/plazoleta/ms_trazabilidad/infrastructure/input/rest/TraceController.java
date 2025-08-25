package com.plazoleta.ms_trazabilidad.infrastructure.input.rest;

import com.plazoleta.ms_trazabilidad.application.dto.request.TraceCreateRequestDto;
import com.plazoleta.ms_trazabilidad.application.dto.response.TraceResponseDto;
import com.plazoleta.ms_trazabilidad.application.mapper.ITraceMapper;
import com.plazoleta.ms_trazabilidad.domain.api.ITraceLogServicePort;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/traces")
@RequiredArgsConstructor
public class TraceController {

    private final ITraceLogServicePort traceLogServicePort;
    private final ITraceMapper  traceMapper;

    @Operation(summary = "Registrar cambio de estado",
            description = "Registra un nuevo cambio de estado en la trazabilidad de un pedido",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Cambio registrado"),
            @ApiResponse(responseCode = "400", description = "Datos de trazabilidad incompletos o inválidos"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido/expirado."),
            @ApiResponse(responseCode = "403", description = "No tienes permisos para registrar trazabilidad")
    })
    @PostMapping
    public ResponseEntity<TraceResponseDto> create(@RequestBody TraceCreateRequestDto req) {
        var saved = traceLogServicePort.registerChange(traceMapper.toModel(req));
        return ResponseEntity.ok(traceMapper.toResponse(saved));
    }

    @Operation(summary = "Listar trazabilidad de un pedido",
            description = "Devuelve la trazabilidad de un pedido para el cliente correspondiente",
            security = @SecurityRequirement(name = "bearerAuth"))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "400", description = "Solicitud inválida"),
            @ApiResponse(responseCode = "401", description = "Autenticación requerida o token inválido/expirado."),
            @ApiResponse(responseCode = "403", description = "No tienes permisos para consultar esta trazabilidad"),
            @ApiResponse(responseCode = "404", description = "Pedido no encontrado o sin trazabilidad")
    })
    @GetMapping("/orders/{orderId}/clients/{clientId}")
    public ResponseEntity<List<TraceResponseDto>> list(
            @PathVariable Long orderId, @PathVariable Long clientId) {
        var list = traceLogServicePort.listByOrderForClient(orderId, clientId)
                .stream().map(traceMapper::toResponse).toList();
        return ResponseEntity.ok(list);
    }
}
