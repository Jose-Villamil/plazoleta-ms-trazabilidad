package com.plazoleta.ms_trazabilidad.application.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class TraceCreateRequestDto {
    private Long orderId;
    private Long clientId;
    private String clientEmail;
    private Long employeeId;
    private String employeeEmail;
    private String oldStatus;
    private String newStatus;
}
