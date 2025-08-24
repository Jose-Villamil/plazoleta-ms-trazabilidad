package com.plazoleta.ms_trazabilidad.domain.usecase;

import com.plazoleta.ms_trazabilidad.domain.api.ITraceLogServicePort;
import com.plazoleta.ms_trazabilidad.domain.exception.DomainException;
import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;
import com.plazoleta.ms_trazabilidad.domain.spi.ITraceLogPersistencePort;

import java.time.Instant;
import java.util.List;

public class TraceLogUseCase implements ITraceLogServicePort {

    private final ITraceLogPersistencePort persistence;

    public TraceLogUseCase(ITraceLogPersistencePort persistence) {
        this.persistence = persistence;
    }

    @Override
    public TraceLog registerChange(TraceLog traceLog) {
        if (traceLog == null || traceLog.getOrderId() == null || traceLog.getClientId() == null
                || traceLog.getNewStatus() == null) {
            throw new DomainException("Datos de trazabilidad incompletos");
        }
        if (traceLog.getAt() == null) traceLog.setAt(Instant.now());
        return persistence.save(traceLog);
    }

    @Override
    public List<TraceLog> listByOrderForClient(Long orderId, Long clientId) {
        return persistence.findByOrderId(orderId)
                .stream()
                .filter(t -> clientId.equals(t.getClientId()))
                .toList();
    }
}

