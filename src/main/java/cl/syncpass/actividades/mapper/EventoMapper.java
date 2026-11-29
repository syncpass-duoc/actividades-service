package cl.syncpass.actividades.mapper;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

import org.springframework.stereotype.Component;

import cl.syncpass.actividades.dto.EventoRequest;
import cl.syncpass.actividades.dto.EventoResponse;
import cl.syncpass.actividades.model.Evento;

@Component
public class EventoMapper {

    public Evento toEntity(EventoRequest request) {
        return new Evento(
            null,
            request.creadoPorUsuarioId(),
            request.titulo().trim(),
            request.lugar().trim(),
            convertirFecha(request.fechaHoraMillis()),
            request.maxCupos(),
            request.latitud(),
            request.longitud()
        );
    }

    public void actualizar(Evento evento, EventoRequest request) {
        evento.setTitulo(request.titulo().trim());
        evento.setLugar(request.lugar().trim());
        evento.setFechaHoraProgramada(convertirFecha(request.fechaHoraMillis()));
        evento.setMaxCupos(request.maxCupos());
        evento.setLatitud(request.latitud());
        evento.setLongitud(request.longitud());
    }

    public EventoResponse toResponse(Evento evento, int cantInscritos) {
        return new EventoResponse(
            evento.getId(),
            evento.getCreadoPorUsuarioId(),
            evento.getTitulo(),
            evento.getLugar(),
            evento.getFechaHoraProgramada().toInstant().toEpochMilli(),
            cantInscritos,
            evento.getMaxCupos(),
            evento.getLatitud(),
            evento.getLongitud()
        );
    }

    private OffsetDateTime convertirFecha(long millis) {
        return Instant.ofEpochMilli(millis).atOffset(ZoneOffset.UTC);
    }
}
