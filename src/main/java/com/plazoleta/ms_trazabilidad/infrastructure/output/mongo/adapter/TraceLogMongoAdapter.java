package com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.adapter;

import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;
import com.plazoleta.ms_trazabilidad.domain.spi.ITraceLogPersistencePort;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.entity.TraceLogDocument;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.mapper.ITraceLogEntityMapper;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.repository.TraceLogRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class TraceLogMongoAdapter implements ITraceLogPersistencePort {

    private final TraceLogRepository  traceLogRepository;
    private final ITraceLogEntityMapper  traceLogEntityMapper;

    @Override
    public TraceLog save(TraceLog log) {
        TraceLogDocument saved = traceLogRepository.save(traceLogEntityMapper.toDoc(log));
        return traceLogEntityMapper.toModel(saved);
    }

    @Override
    public List<TraceLog> findByOrderId(Long orderId) {
        return traceLogRepository.findByOrderIdOrderByAtAsc(orderId)
                .stream().map(traceLogEntityMapper::toModel).toList();
    }
}

