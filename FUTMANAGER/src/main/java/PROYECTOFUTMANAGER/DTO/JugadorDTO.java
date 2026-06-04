package PROYECTOFUTMANAGER.DTO;

/**
 * DTO para Jugador.
 * Contiene los datos del jugador más su CartaFutDTO anidada.
 * No contiene referencia al Equipo (se evita la recursión bidireccional).
 */
public class JugadorDTO {

    private Long id;
    private String nombre;
    private String posicion;
    private CartaFutDTO cartaFut; // Nombre en camelCase esperado por el frontend

    public JugadorDTO() {}

    public JugadorDTO(Long id, String nombre, String posicion, CartaFutDTO cartaFut) {
        this.id = id;
        this.nombre = nombre;
        this.posicion = posicion;
        this.cartaFut = cartaFut;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPosicion() { return posicion; }
    public CartaFutDTO getCartaFut() { return cartaFut; }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setId(Long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPosicion(String posicion) { this.posicion = posicion; }
    public void setCartaFut(CartaFutDTO cartaFut) { this.cartaFut = cartaFut; }
}
