package com.plazoleta.ms_trazabilidad.application.mapper;

import com.plazoleta.ms_trazabilidad.application.dto.request.TraceCreateRequestDto;
import com.plazoleta.ms_trazabilidad.application.dto.response.TraceResponseDto;
import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ITraceMapper {
    TraceLog toModel(TraceCreateRequestDto req);
    TraceResponseDto toResponse(TraceLog log);
}
