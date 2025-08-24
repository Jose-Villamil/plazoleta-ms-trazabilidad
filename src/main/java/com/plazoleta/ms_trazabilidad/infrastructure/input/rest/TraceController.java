package com.plazoleta.ms_trazabilidad.infrastructure.input.rest;

import com.plazoleta.ms_trazabilidad.application.dto.request.TraceCreateRequestDto;
import com.plazoleta.ms_trazabilidad.application.dto.response.TraceResponseDto;
import com.plazoleta.ms_trazabilidad.application.mapper.ITraceMapper;
import com.plazoleta.ms_trazabilidad.domain.api.ITraceLogServicePort;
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

    @PostMapping
    public ResponseEntity<TraceResponseDto> create(@RequestBody TraceCreateRequestDto req) {
        var saved = traceLogServicePort.registerChange(traceMapper.toModel(req));
        return ResponseEntity.ok(traceMapper.toResponse(saved));
    }

    @GetMapping("/orders/{orderId}/clients/{clientId}")
    public ResponseEntity<List<TraceResponseDto>> list(
            @PathVariable Long orderId, @PathVariable Long clientId) {
        var list = traceLogServicePort.listByOrderForClient(orderId, clientId)
                .stream().map(traceMapper::toResponse).toList();
        return ResponseEntity.ok(list);
    }
}
