package PROYECTOFUTMANAGER.Entidades;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Data
@Table(name = "cartas_fut")
public class CartaFut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int ritmo;
    private int tiro;
    private int pase;
    private int regate;
    private int defensa;
    private int fisico;
    private int mediaGlobal;

    // Relación 1 a 1 inversa con Jugador
    @OneToOne
    @JoinColumn(name = "jugador_id")
    @JsonBackReference
    private Jugador jugador;

    // FORZAR GETTER PARA EVITAR ERRORES DE COMPILACIÓN EN LOS TESTS
    public int getMediaGlobal() {
        return this.mediaGlobal;
    }
}