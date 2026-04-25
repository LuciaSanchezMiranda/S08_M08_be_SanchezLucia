package vallegrande.edu.LuciaSanchez.service;

import vallegrande.edu.LuciaSanchez.model.SolicitudCita;
import java.util.List;
import java.util.Optional;

public interface SolicitudCitaService {
    
    List<SolicitudCita> listar();
    
    List<SolicitudCita> listarTodos();
    
    Optional<SolicitudCita> obtenerPorId(Integer id);
    
    SolicitudCita crear(SolicitudCita solicitud);
    
    SolicitudCita actualizar(Integer id, SolicitudCita solicitud);
    
    void eliminar(Integer id);
    
    void restaurar(Integer id);
    
    List<SolicitudCita> listarPorEstado(String estado);
}
