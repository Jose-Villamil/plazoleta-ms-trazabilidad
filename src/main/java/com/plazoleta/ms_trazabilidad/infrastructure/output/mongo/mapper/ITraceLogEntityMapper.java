package com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.mapper;


import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;
import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.entity.TraceLogDocument;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface ITraceLogEntityMapper {
    TraceLogDocument toDoc(TraceLog model);
    TraceLog toModel(TraceLogDocument doc);
}

