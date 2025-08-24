package com.plazoleta.ms_trazabilidad.domain.spi;

import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;

import java.util.List;

public interface ITraceLogPersistencePort {
    TraceLog save(TraceLog log);
    List<TraceLog> findByOrderId(Long orderId);
}

