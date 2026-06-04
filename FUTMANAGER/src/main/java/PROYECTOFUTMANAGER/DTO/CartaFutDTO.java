package PROYECTOFUTMANAGER.DTO;

/**
 * DTO para CartaFut.
 * Expone los atributos de la carta sin referencias a la entidad Jugador,
 * eliminando cualquier riesgo de recursión infinita en la serialización JSON.
 */
public class CartaFutDTO {

    private Long id;
    private int mediaGlobal;
    private int ritmo;
    private int tiro;
    private int pase;
    private int regate;
    private int defensa;
    private int fisico;

    public CartaFutDTO() {}

    public CartaFutDTO(Long id, int mediaGlobal, int ritmo, int tiro, int pase, int regate, int defensa, int fisico) {
        this.id = id;
        this.mediaGlobal = mediaGlobal;
        this.ritmo = ritmo;
        this.tiro = tiro;
        this.pase = pase;
        this.regate = regate;
        this.defensa = defensa;
        this.fisico = fisico;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public Long getId() { return id; }
    public int getMediaGlobal() { return mediaGlobal; }
    public int getRitmo() { return ritmo; }
    public int getTiro() { return tiro; }
    public int getPase() { return pase; }
    public int getRegate() { return regate; }
    public int getDefensa() { return defensa; }
    public int getFisico() { return fisico; }

    // ─── Setters ──────────────────────────────────────────────────────────────

    public void setId(Long id) { this.id = id; }
    public void setMediaGlobal(int mediaGlobal) { this.mediaGlobal = mediaGlobal; }
    public void setRitmo(int ritmo) { this.ritmo = ritmo; }
    public void setTiro(int tiro) { this.tiro = tiro; }
    public void setPase(int pase) { this.pase = pase; }
    public void setRegate(int regate) { this.regate = regate; }
    public void setDefensa(int defensa) { this.defensa = defensa; }
    public void setFisico(int fisico) { this.fisico = fisico; }
}
