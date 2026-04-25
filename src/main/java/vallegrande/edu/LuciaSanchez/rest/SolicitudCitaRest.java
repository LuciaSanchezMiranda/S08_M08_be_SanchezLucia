package vallegrande.edu.LuciaSanchez.rest;


import vallegrande.edu.LuciaSanchez.model.SolicitudCita;
import vallegrande.edu.LuciaSanchez.service.SolicitudCitaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/solicitudes")
@CrossOrigin(origins = "*")
@Tag(name = "Solicitud de Cita", description = "API CRUD para gestionar solicitudes de cita de mascotas")
public class SolicitudCitaRest {

    @Autowired
    private SolicitudCitaService solicitudCitaService;

    /**
     * GET - Listar todas las solicitudes de cita
     * @return Lista de solicitudes
     */
    @GetMapping
    @Operation(summary = "Listar todas las solicitudes", description = "Retorna todas las solicitudes de cita registradas")
    @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente")
    public ResponseEntity<List<SolicitudCita>> listar() {
        List<SolicitudCita> solicitudes = solicitudCitaService.listar();
        return new ResponseEntity<>(solicitudes, HttpStatus.OK);
    }

    /**
     * GET - Obtener una solicitud por ID
     * @param id ID de la solicitud
     * @return Solicitud encontrada
     */
    @GetMapping("/{id}")
    @Operation(summary = "Obtener solicitud por ID", description = "Retorna una solicitud específica por su identificador")
    @ApiResponse(responseCode = "200", description = "Solicitud encontrada")
    @ApiResponse(responseCode = "404", description = "Solicitud no encontrada")
    public ResponseEntity<SolicitudCita> obtenerPorId(@PathVariable Integer id) {
        Optional<SolicitudCita> solicitud = solicitudCitaService.obtenerPorId(id);
        if (solicitud.isPresent()) {
            return new ResponseEntity<>(solicitud.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    /**
     * GET - Listar solicitudes por estado
     * @param estado Estado de la solicitud
     * @return Lista de solicitudes con ese estado
     */
    @GetMapping("/estado/{estado}")
    @Operation(summary = "Listar por estado", description = "Retorna todas las solicitudes con un estado específico (ej: Pendiente, Confirmado)")
    @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente")
    public ResponseEntity<List<SolicitudCita>> listarPorEstado(@PathVariable String estado) {
        List<SolicitudCita> solicitudes = solicitudCitaService.listarPorEstado(estado);
        return new ResponseEntity<>(solicitudes, HttpStatus.OK);
    }

    /**
     * POST - Crear una nueva solicitud de cita
     * @param solicitud Datos de la solicitud
     * @return Solicitud creada
     */
    @PostMapping
    @Operation(summary = "Crear solicitud", description = "Crea una nueva solicitud de cita")
    @ApiResponse(responseCode = "201", description = "Solicitud creada exitosamente")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<SolicitudCita> crear(@RequestBody SolicitudCita solicitud) {
        try {
            SolicitudCita nuevaSolicitud = solicitudCitaService.crear(solicitud);
            return new ResponseEntity<>(nuevaSolicitud, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * PUT - Actualizar una solicitud existente
     * @param id ID de la solicitud
     * @param solicitud Nuevos datos de la solicitud
     * @return Solicitud actualizada
     */
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar solicitud", description = "Actualiza los datos de una solicitud existente")
    @ApiResponse(responseCode = "200", description = "Solicitud actualizada exitosamente")
    @ApiResponse(responseCode = "404", description = "Solicitud no encontrada")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public ResponseEntity<SolicitudCita> actualizar(@PathVariable Integer id, 
                                                     @RequestBody SolicitudCita solicitud) {
        try {
            SolicitudCita solicitudActualizada = solicitudCitaService.actualizar(id, solicitud);
            return new ResponseEntity<>(solicitudActualizada, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * DELETE - Eliminar (soft delete) una solicitud
     * @param id ID de la solicitud
     * @return Respuesta de eliminación
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar solicitud", description = "Realiza un soft delete de la solicitud (marca como eliminada)")
    @ApiResponse(responseCode = "204", description = "Solicitud eliminada exitosamente")
    @ApiResponse(responseCode = "404", description = "Solicitud no encontrada")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        try {
            solicitudCitaService.eliminar(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * PUT - Restaurar una solicitud eliminada
     * @param id ID de la solicitud
     * @return Solicitud restaurada
     */
    @PutMapping("/{id}/restaurar")
    @Operation(summary = "Restaurar solicitud", description = "Restaura una solicitud que fue eliminada")
    @ApiResponse(responseCode = "200", description = "Solicitud restaurada exitosamente")
    @ApiResponse(responseCode = "404", description = "Solicitud no encontrada")
    public ResponseEntity<SolicitudCita> restaurar(@PathVariable Integer id) {
        try {
            solicitudCitaService.restaurar(id);
            Optional<SolicitudCita> solicitudRestaurada = solicitudCitaService.obtenerPorId(id);
            if (solicitudRestaurada.isPresent()) {
                return new ResponseEntity<>(solicitudRestaurada.get(), HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
