package cl.syncpass.actividades.service;

import java.util.List;
import java.util.Objects;

import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import cl.syncpass.actividades.dto.EventoRequest;
import cl.syncpass.actividades.dto.EventoResponse;
import cl.syncpass.actividades.mapper.EventoMapper;
import cl.syncpass.actividades.model.Evento;
import cl.syncpass.actividades.repository.EventoRepository;

@Service
@Transactional(readOnly = true)
public class EventoService {

    private final EventoRepository repository;
    private final EventoMapper mapper;

    public EventoService(EventoRepository repository, EventoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public EventoResponse crear(EventoRequest request) {
        validarDocente(request.creadoPorUsuarioId());

        Evento evento = mapper.toEntity(request);

        return responder(repository.save(evento));
    }

    public List<EventoResponse> listar() {
        return repository.findAll(Sort.by("fechaHoraProgramada"))
            .stream()
            .map(this::responder)
            .toList();
    }

    public EventoResponse obtener(Long id) {
        return responder(buscar(id));
    }

    @Transactional
    public EventoResponse actualizar(Long id, EventoRequest request) {
        Evento evento = buscar(id);

        validarDocente(request.creadoPorUsuarioId());

        if (!Objects.equals(evento.getCreadoPorUsuarioId(), request.creadoPorUsuarioId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "El evento le pertenece a otro docente");
        }

        long inscritos = repository.contarInscritos(id);
        
        if (request.maxCupos() < inscritos) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Los cupos no pueden ser menores que los inscritos");
        }

        mapper.actualizar(evento, request);

        return responder(evento);
    }

    private Evento buscar(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Evento no encontrado"
            )
        );
    }

    private void validarDocente(Long usuarioId) {
        if (!repository.esDocente(usuarioId)) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "El usuario no es DOCENTE"
            );
        }
    }

    private EventoResponse responder(Evento evento) {
        int inscritos = Math.toIntExact(
            repository.contarInscritos(evento.getId())
        );

        return mapper.toResponse(evento, inscritos);
    }
}
