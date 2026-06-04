package PROYECTOFUTMANAGER.DTO;

import java.util.List;

/**
 * DTO para Equipo.
 * Contiene los datos del equipo y la lista de JugadorDTO anidados.
 * Es el objeto raíz que devuelve GET /api/equipos.
 */
public class EquipoDTO {

    private Long id;
    private String nombre;
    private String liga;
    private List<JugadorDTO> jugadores;

    public EquipoDTO() {}

    public EquipoDTO(Long id, String nombre, String liga, List<JugadorDTO> jugadores) {
        this.id = id;
        this.nombre = nombre;
        this.liga = liga;
        this.jugadores = jugadores;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getLiga() { return liga; }
    public List<JugadorDTO> getJugadores() { return jugadores; }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setLiga(String liga) { this.liga = liga; }
    public void setJugadores(List<JugadorDTO> jugadores) { this.jugadores = jugadores; }
}
