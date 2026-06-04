package PROYECTOFUTMANAGER.Controlador;

import PROYECTOFUTMANAGER.DTO.EquipoDTO;
import PROYECTOFUTMANAGER.Entidades.CartaFut;
import PROYECTOFUTMANAGER.Entidades.Equipo;
import PROYECTOFUTMANAGER.Entidades.Jugador;
import PROYECTOFUTMANAGER.Servicio.FutService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// CORS gestionado globalmente en Config/WebConfig.java
@RestController
@RequestMapping("/api")
public class FutController {

    private final FutService service;

    // Inyección por constructor utilizando tu servicio
    public FutController(FutService service) {
        this.service = service;
    }

    // ==========================================
    // ENDPOINTS DE EQUIPOS
    // ==========================================

    /**
     * GET /api/equipos
     * Devuelve todos los equipos con sus jugadores y cartas FUT anidados.
     * Usa el DTO de respuesta para evitar recursión infinita y el problema N+1.
     */
    @GetMapping("/equipos")
    public List<EquipoDTO> obtenerTodosLosEquipos() {
        return service.listarEquiposDTO();
    }

    @GetMapping("/equipos/{id}")
    public ResponseEntity<Equipo> obtenerEquipoPorId(@PathVariable Long id) {
        return service.buscarEquipoPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/equipos")
    public ResponseEntity<Equipo> crearEquipo(@RequestBody Equipo equipo) {
        Equipo nuevoEquipo = service.guardarEquipo(equipo);
        return new ResponseEntity<>(nuevoEquipo, HttpStatus.CREATED);
    }

    @DeleteMapping("/equipos/{id}")
    public ResponseEntity<Void> borrarEquipo(@PathVariable Long id) {
        try {
            service.eliminarEquipo(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ==========================================
    // ENDPOINTS DE JUGADORES
    // ==========================================

    @GetMapping("/jugadores")
    public List<Jugador> obtenerTodosLosJugadores() {
        return service.listarJugadores();
    }

    @PostMapping("/jugadores/equipo/{equipoId}")
    public ResponseEntity<Jugador> crearJugador(@RequestBody Jugador jugador, @PathVariable Long equipoId) {
        try {
            Jugador nuevoJugador = service.guardarJugador(jugador, equipoId);
            return new ResponseEntity<>(nuevoJugador, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/jugadores/{id}")
    public ResponseEntity<Void> borrarJugador(@PathVariable Long id) {
        try {
            service.eliminarJugador(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ==========================================
    // ENDPOINTS DE CARTAS FUT
    // ==========================================

    @PostMapping("/cartas/jugador/{jugadorId}")
    public ResponseEntity<CartaFut> crearCartaFut(@RequestBody CartaFut carta, @PathVariable Long jugadorId) {
        try {
            CartaFut nuevaCarta = service.guardarCartaFUT(carta, jugadorId);
            return new ResponseEntity<>(nuevaCarta, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
