package cl.syncpass.actividades.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record EventoRequest (
    @NotNull @Positive Long creadoPorUsuarioId,
    @NotBlank @Size(max = 160) String titulo,
    @NotBlank @Size(max = 200) String lugar,
    @NotNull @Positive Long fechaHoraMillis,
    @NotNull @Positive Integer maxCupos,
    @DecimalMin("-90.0") @DecimalMax("90.0") BigDecimal latitud,
    @DecimalMin("-180.0") @DecimalMax("180.0") BigDecimal longitud
) {

}
