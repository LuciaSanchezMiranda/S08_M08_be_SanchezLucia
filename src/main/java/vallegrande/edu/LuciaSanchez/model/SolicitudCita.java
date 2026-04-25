package vallegrande.edu.LuciaSanchez.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;

@Entity
@Table(name = "solicitud_cita", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SolicitudCita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdSolicitud")
    private Integer idSolicitud;

    @Column(name = "NombreCompleto", nullable = false, length = 100)
    private String nombreCompleto;

    @Column(name = "Correo", nullable = false, length = 100)
    private String correo;

    @Column(name = "Telefono", nullable = false, length = 20)
    private String telefono;

    @Column(name = "NombreMascota", nullable = false, length = 100)
    private String nombreMascota;

    @Column(name = "Servicio", nullable = false, length = 100)
    private String servicio;

    @Column(name = "Mensaje", nullable = false, length = 500)
    private String mensaje;

    @Column(name = "Estado", length = 20)
    private String estado = "Pendiente";

    @Column(name = "FechaCreacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Column(name = "FechaActualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "FechaEliminacion")
    private LocalDateTime fechaEliminacion;

    @Column(name = "FechaRestauracion")
    private LocalDateTime fechaRestauracion;
}