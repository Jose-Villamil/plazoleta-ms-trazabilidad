package com.plazoleta.ms_trazabilidad;

import com.plazoleta.ms_trazabilidad.domain.exception.DomainException;
import com.plazoleta.ms_trazabilidad.domain.model.TraceLog;
import com.plazoleta.ms_trazabilidad.domain.spi.ITraceLogPersistencePort;
import com.plazoleta.ms_trazabilidad.domain.usecase.TraceLogUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TraceLogUseCaseTest {

    @Mock
    ITraceLogPersistencePort persistence;

    @InjectMocks
    TraceLogUseCase useCase;

    private TraceLog trace(Instant at, Long orderId, Long clientId, String newStatus) {
        TraceLog t = new TraceLog();
        t.setAt(at);
        t.setOrderId(orderId);
        t.setClientId(clientId);
        t.setNewStatus(newStatus);
        return t;
    }

    @Test
    void registerChange_throws_whenTraceIsNull() {
        assertThrows(DomainException.class, () -> useCase.registerChange(null));
        verifyNoInteractions(persistence);
    }

    @Test
    void registerChange_throws_whenOrderIdIsNull() {
        TraceLog t = trace(null, null, 1001L, "PENDIENTE");
        assertThrows(DomainException.class, () -> useCase.registerChange(t));
        verifyNoInteractions(persistence);
    }

    @Test
    void registerChange_throws_whenClientIdIsNull() {
        TraceLog t = trace(null, 77L, null, "PENDIENTE");
        assertThrows(DomainException.class, () -> useCase.registerChange(t));
        verifyNoInteractions(persistence);
    }

    @Test
    void registerChange_throws_whenNewStatusIsNull() {
        TraceLog t = trace(null, 77L, 1001L, null);
        assertThrows(DomainException.class, () -> useCase.registerChange(t));
        verifyNoInteractions(persistence);
    }

    @Test
    void listByOrderForClient_returnsOnlyClientMatches() {
        Long orderId = 77L;
        Long clientId = 1001L;

        TraceLog t1 = trace(Instant.now(), orderId, clientId, "PENDIENTE");
        TraceLog t2 = trace(Instant.now(), orderId, 2002L, "EN_PREPARACION");
        TraceLog t3 = trace(Instant.now(), orderId, clientId, "LISTO");

        when(persistence.findByOrderId(orderId)).thenReturn(List.of(t1, t2, t3));

        List<TraceLog> out = useCase.listByOrderForClient(orderId, clientId);

        assertEquals(2, out.size());
        assertTrue(out.stream().allMatch(t -> clientId.equals(t.getClientId())));
        verify(persistence).findByOrderId(orderId);
        verifyNoMoreInteractions(persistence);
    }

    @Test
    void listByOrderForClient_returnsEmpty_whenNoMatch() {
        Long orderId = 77L;
        Long clientId = 1001L;

        TraceLog otherClient = trace(Instant.now(), orderId, 5555L, "PENDIENTE");
        when(persistence.findByOrderId(orderId)).thenReturn(List.of(otherClient));

        List<TraceLog> out = useCase.listByOrderForClient(orderId, clientId);

        assertTrue(out.isEmpty());
        verify(persistence).findByOrderId(orderId);
        verifyNoMoreInteractions(persistence);
    }
}

