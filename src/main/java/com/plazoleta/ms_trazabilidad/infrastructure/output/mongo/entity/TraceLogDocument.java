package com.plazoleta.ms_trazabilidad.infrastructure.output.mongo.entity;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Document("trazabilidad")
@Getter
@Setter
public class TraceLogDocument {
    @Id
    private String id;
    @Field("id_pedido")
    private Long orderId;
    @Field("id_cliente")
    private Long clientId;
    @Field("correo_cliente")
    private String clientEmail;
    @Field("id_empleado")
    private Long employeeId;
    @Field("correo_empleado")
    private String employeeEmail;
    @Field("estado_anterior")
    private String oldStatus;
    @Field("estado_nuevo")
    private String newStatus;
    @Field("fecha")
    private Instant at;
}
