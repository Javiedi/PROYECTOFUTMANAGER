package PROYECTOFUTMANAGER.Entidades;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Data
@Table(name = "jugadores")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String posicion;

    // Muchos jugadores pertenecen a un único Equipo
    @ManyToOne
    @JoinColumn(name = "equipo_id")
    @JsonBackReference // Evita que al pintar el equipo se vuelva a pintar el jugador en bucle
    private Equipo equipo;

    // Relación 1 a 1: Un jugador tiene una única carta FUT
    @OneToOne(mappedBy = "jugador", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private CartaFut cartaFUT;

}
