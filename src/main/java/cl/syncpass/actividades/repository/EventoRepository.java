package cl.syncpass.actividades.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import cl.syncpass.actividades.model.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {

    @Query(value = """
        SELECT COUNT(*)
        FROM public.inscripciones
        WHERE evento_id = :eventoId AND estado = 'INSCRITO' 
        """, nativeQuery = true)
    long contarInscritos(@Param("eventoId") Long eventoId);

    @Query(value = """
        SELECT EXISTS (
            SELECT 1 FROM public.usuarios
            WHERE id = :usuarioId AND rol = 'DOCENTE'
        )
        """, nativeQuery = true)
    boolean esDocente(@Param("usuarioId") Long usuarioId);
}
