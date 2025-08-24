package com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.repository;

import com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.entity.TraceLogDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TraceLogRepository extends MongoRepository<TraceLogDocument, String> {
    List<TraceLogDocument> findByOrderIdOrderByAtAsc(Long orderId);
}

