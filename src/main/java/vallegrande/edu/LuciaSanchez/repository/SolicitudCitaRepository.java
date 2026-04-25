package vallegrande.edu.LuciaSanchez.repository;

import vallegrande.edu.LuciaSanchez.model.SolicitudCita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SolicitudCitaRepository extends JpaRepository<SolicitudCita, Integer> {
    
    List<SolicitudCita> findByEstado(String estado);
    
    List<SolicitudCita> findByCorreo(String correo);
    
    List<SolicitudCita> findByFechaEliminacionIsNull();
}
