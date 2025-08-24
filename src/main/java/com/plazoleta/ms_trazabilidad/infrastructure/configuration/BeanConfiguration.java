package com.plazoleta.ms_trazabilidad.infrastructure.configuration;

import com.plazoleta.ms_trazabilidad.domain.api.ITraceLogServicePort;
import com.plazoleta.ms_trazabilidad.domain.spi.ITraceLogPersistencePort;
import com.plazoleta.ms_trazabilidad.domain.usecase.TraceLogUseCase;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.adapter.TraceLogMongoAdapter;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.mapper.ITraceLogEntityMapper;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.repository.TraceLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final TraceLogRepository  traceLogRepository;
    private final ITraceLogEntityMapper  traceLogEntityMapper;

    @Bean
    public ITraceLogPersistencePort tracePersistencePort() {
        return new TraceLogMongoAdapter(traceLogRepository, traceLogEntityMapper);
    }

    @Bean
    public ITraceLogServicePort traceServicePort() {
        return new TraceLogUseCase(tracePersistencePort());
    }
}

