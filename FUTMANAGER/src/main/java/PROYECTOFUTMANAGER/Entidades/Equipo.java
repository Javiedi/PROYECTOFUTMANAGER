package PROYECTOFUTMANAGER.Entidades;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import java.util.List;

@Entity
@Data
@Table(name = "equipos")
public class Equipo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String liga;

    // Relación 1 a Muchos: Un equipo tiene muchos jugadores
    // mappedBy apunta al atributo "equipo" dentro de la clase Jugador
    @OneToMany(mappedBy = "equipo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference // Controla la serialización JSON para evitar bucles infinitos
    private List<Jugador> jugadores;
}
