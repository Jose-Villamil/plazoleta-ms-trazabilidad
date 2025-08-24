package com.plazoleta.ms_trazabilidad.domain.api;

import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;

import java.util.List;

public interface ITraceLogServicePort {
    TraceLog registerChange(TraceLog log);
    List<TraceLog> listByOrderForClient(Long orderId, Long clientId);
}
