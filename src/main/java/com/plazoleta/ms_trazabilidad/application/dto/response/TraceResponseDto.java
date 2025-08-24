package com.plazoleta.ms_trazabilidad.application.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class TraceResponseDto {
    private String id;
    private Long orderId;
    private Long clientId;
    private String clientEmail;
    private Long employeeId;
    private String employeeEmail;
    private String oldStatus;
    private String newStatus;
    private Instant at;
}

