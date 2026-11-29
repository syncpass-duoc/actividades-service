package cl.syncpass.actividades.dto;

import java.math.BigDecimal;

public record EventoResponse (
    Long id,
    Long creadoPorUsuarioId,
    String titulo,
    String lugar,
    long fechaHoraMillis,
    int cantInscritos,
    int maxCupos,
    BigDecimal latitud,
    BigDecimal longitud
) {

}
