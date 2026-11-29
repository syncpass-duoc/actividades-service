package cl.syncpass.actividades.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.GenerationType;

@Getter
@Setter

@Entity
@Table(name = "eventos")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Evento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "creado_por_usuario_id")
    private Long creadoPorUsuarioId;

    @Column(nullable = false, length = 160)
    private String titulo;

    @Column(nullable = false, length = 200)
    private String lugar;

    @Column(name = "fecha_hora_programada", nullable = false)
    private OffsetDateTime fechaHoraProgramada;

    @Column(name = "max_cupos", nullable = false)
    private int maxCupos;

    @Column(precision = 9, scale = 6)
    private BigDecimal latitud;

    @Column(precision = 9, scale = 6)
    private BigDecimal longitud;
}
