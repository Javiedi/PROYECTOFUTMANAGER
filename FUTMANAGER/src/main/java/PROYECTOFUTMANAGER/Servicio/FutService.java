package PROYECTOFUTMANAGER.Servicio;

import PROYECTOFUTMANAGER.DTO.CartaFutDTO;
import PROYECTOFUTMANAGER.DTO.EquipoDTO;
import PROYECTOFUTMANAGER.DTO.JugadorDTO;
import PROYECTOFUTMANAGER.Entidades.CartaFut;
import PROYECTOFUTMANAGER.Entidades.Equipo;
import PROYECTOFUTMANAGER.Entidades.Jugador;
import PROYECTOFUTMANAGER.Repositorio.CartaFutRepositorio;
import PROYECTOFUTMANAGER.Repositorio.EquipoRepositorio;
import PROYECTOFUTMANAGER.Repositorio.JugadorRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FutService {

    private final EquipoRepositorio equipoRepo;
    private final JugadorRepositorio jugadorRepo;
    private final CartaFutRepositorio cartaRepo;

    // Usamos inyección por constructor, que es la forma más limpia y profesional
    public FutService(EquipoRepositorio equipoRepo, JugadorRepositorio jugadorRepo, CartaFutRepositorio cartaRepo) {
        this.equipoRepo = equipoRepo;
        this.jugadorRepo = jugadorRepo;
        this.cartaRepo = cartaRepo;
    }

    // ==========================================
    // CRUD DE EQUIPOS
    // ==========================================

    /**
     * Devuelve todos los equipos como DTOs con jugadores y cartas ya cargados.
     * Usa JOIN FETCH para evitar el problema N+1 (una sola consulta SQL).
     * El mapeo a DTO evita la recursión infinita en la serialización JSON.
     */
    public List<EquipoDTO> listarEquiposDTO() {
        List<Equipo> equipos = equipoRepo.findAllWithJugadoresAndCartas();

        return equipos.stream()
                .map(equipo -> {
                    // Mapeamos cada jugador a su DTO con su carta anidada
                    List<JugadorDTO> jugadoresDTO = equipo.getJugadores().stream()
                            .map(jugador -> {
                                CartaFutDTO cartaFutDTO = null;
                                if (jugador.getCartaFUT() != null) {
                                    CartaFut c = jugador.getCartaFUT();
                                    cartaFutDTO = new CartaFutDTO(
                                            c.getId(),
                                            c.getMediaGlobal(),
                                            c.getRitmo(),
                                            c.getTiro(),
                                            c.getPase(),
                                            c.getRegate(),
                                            c.getDefensa(),
                                            c.getFisico()
                                    );
                                }
                                return new JugadorDTO(
                                        jugador.getId(),
                                        jugador.getNombre(),
                                        jugador.getPosicion(),
                                        cartaFutDTO
                                );
                            })
                            .collect(Collectors.toList());

                    return new EquipoDTO(
                            equipo.getId(),
                            equipo.getNombre(),
                            equipo.getLiga(),
                            jugadoresDTO
                    );
                })
                .collect(Collectors.toList());
    }

    public List<Equipo> listarEquipos() {
        return equipoRepo.findAll();
    }

    public Optional<Equipo> buscarEquipoPorId(Long id) {
        return equipoRepo.findById(id);
    }

    public Equipo guardarEquipo(Equipo equipo) {
        return equipoRepo.save(equipo);
    }

    public void eliminarEquipo(Long id) {
        equipoRepo.deleteById(id);
    }

    // ==========================================
    // CRUD DE JUGADORES
    // ==========================================

    public List<Jugador> listarJugadores() {
        return jugadorRepo.findAll();
    }

    public Optional<Jugador> buscarJugadorPorId(Long id) {
        return jugadorRepo.findById(id);
    }

    // Al guardar un jugador, necesitamos asignarle el equipo al que pertenece
    public Jugador guardarJugador(Jugador jugador, Long equipoId) {
        Optional<Equipo> equipoOpt = equipoRepo.findById(equipoId);
        if (equipoOpt.isPresent()) {
            jugador.setEquipo(equipoOpt.get());
            return jugadorRepo.save(jugador);
        }
        throw new RuntimeException("No se puede crear el jugador: El equipo con ID " + equipoId + " no existe.");
    }

    public void eliminarJugador(Long id) {
        jugadorRepo.deleteById(id);
    }

    // ==========================================
    // CRUD DE CARTAS FUT
    // ==========================================

    // Al guardar la carta, calculamos la media automáticamente y la enlazamos al
    // jugador
    public CartaFut guardarCartaFUT(CartaFut carta, Long jugadorId) {
        Optional<Jugador> jugadorOpt = jugadorRepo.findById(jugadorId);
        if (jugadorOpt.isPresent()) {
            // Lógica de negocio: Calcular la media aritmética de los 6 atributos
            int sumaAtributos = carta.getRitmo() + carta.getTiro() + carta.getPase()
                    + carta.getRegate() + carta.getDefensa() + carta.getFisico();
            int media = (int) Math.round(sumaAtributos / 6.0);

            carta.setMediaGlobal(media);
            carta.setJugador(jugadorOpt.get());

            return cartaRepo.save(carta);
        }
        throw new RuntimeException("No se puede crear la carta: El jugador con ID " + jugadorId + " no existe.");
    }

    public Optional<CartaFut> buscarCartaPorId(Long id) {
        return cartaRepo.findById(id);
    }

    public void eliminarCartaFUT(Long id) {
        cartaRepo.deleteById(id);
    }
}
