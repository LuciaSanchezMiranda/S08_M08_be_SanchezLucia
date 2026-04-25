package vallegrande.edu.LuciaSanchez.service.impl;

import vallegrande.edu.LuciaSanchez.model.SolicitudCita;
import vallegrande.edu.LuciaSanchez.repository.SolicitudCitaRepository;
import vallegrande.edu.LuciaSanchez.service.SolicitudCitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SolicitudCitaServiceImpl implements SolicitudCitaService {

    private static final Logger logger = LoggerFactory.getLogger(SolicitudCitaServiceImpl.class);

    @Autowired
    private SolicitudCitaRepository solicitudCitaRepository;

    @Override
    public List<SolicitudCita> listar() {
        logger.info("Listando TODAS las solicitudes de cita");
        List<SolicitudCita> solicitudes = solicitudCitaRepository.findAll();
        logger.info("Se encontraron {} solicitudes", solicitudes.size());
        return solicitudes;
    }

    @Override
    public List<SolicitudCita> listarTodos() {
        logger.info("Listando TODAS las solicitudes (incluyendo eliminadas)");
        List<SolicitudCita> solicitudes = solicitudCitaRepository.findAll();
        logger.info("Se encontraron {} solicitudes en total", solicitudes.size());
        return solicitudes;
    }

    @Override
    public Optional<SolicitudCita> obtenerPorId(Integer id) {
        Optional<SolicitudCita> solicitud = solicitudCitaRepository.findById(id);
        if (solicitud.isPresent() && solicitud.get().getFechaEliminacion() == null) {
            return solicitud;
        }
        return Optional.empty();
    }

    @Override
    public SolicitudCita crear(SolicitudCita solicitud) {
        solicitud.setFechaCreacion(LocalDateTime.now());
        solicitud.setEstado("Pendiente");
        return solicitudCitaRepository.save(solicitud);
    }

    @Override
    public SolicitudCita actualizar(Integer id, SolicitudCita solicitud) {
        Optional<SolicitudCita> solicitudExistente = solicitudCitaRepository.findById(id);
        
        if (solicitudExistente.isPresent()) {
            SolicitudCita s = solicitudExistente.get();
            
            if (s.getFechaEliminacion() != null) {
                throw new RuntimeException("No se puede actualizar una solicitud eliminada");
            }
            
            s.setNombreCompleto(solicitud.getNombreCompleto());
            s.setCorreo(solicitud.getCorreo());
            s.setTelefono(solicitud.getTelefono());
            s.setNombreMascota(solicitud.getNombreMascota());
            s.setServicio(solicitud.getServicio());
            s.setMensaje(solicitud.getMensaje());
            s.setEstado(solicitud.getEstado());
            s.setFechaActualizacion(LocalDateTime.now());
            
            return solicitudCitaRepository.save(s);
        }
        
        throw new RuntimeException("Solicitud no encontrada con ID: " + id);
    }

    @Override
    public void eliminar(Integer id) {
        Optional<SolicitudCita> solicitud = solicitudCitaRepository.findById(id);
        
        if (solicitud.isPresent()) {
            SolicitudCita s = solicitud.get();
            s.setFechaEliminacion(LocalDateTime.now());
            solicitudCitaRepository.save(s);
        } else {
            throw new RuntimeException("Solicitud no encontrada con ID: " + id);
        }
    }

    @Override
    public void restaurar(Integer id) {
        Optional<SolicitudCita> solicitud = solicitudCitaRepository.findById(id);
        
        if (solicitud.isPresent()) {
            SolicitudCita s = solicitud.get();
            s.setFechaEliminacion(null);
            s.setFechaRestauracion(LocalDateTime.now());
            solicitudCitaRepository.save(s);
        } else {
            throw new RuntimeException("Solicitud no encontrada con ID: " + id);
        }
    }

    @Override
    public List<SolicitudCita> listarPorEstado(String estado) {
        return solicitudCitaRepository.findByEstado(estado);
    }
}
