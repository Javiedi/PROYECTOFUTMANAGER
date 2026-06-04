package PROYECTOFUTMANAGER.Controlador;

import PROYECTOFUTMANAGER.Entidades.Jugador;
import PROYECTOFUTMANAGER.Servicio.FutService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jugadores")
public class JugadorController {

    private final FutService futService;

    public JugadorController(FutService futService) {
        this.futService = futService;
    }

    // Aquí usamos el método que ya tienes en tu FutService
    @PostMapping("/{equipoId}")
    public Jugador crearJugador(@RequestBody Jugador jugador, @PathVariable Long equipoId) {
        return futService.guardarJugador(jugador, equipoId);
    }
}