package PROYECTOFUTMANAGER.Repositorio;

import PROYECTOFUTMANAGER.Entidades.Jugador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepositorio extends JpaRepository<Jugador, Long> {
    // Métodos automáticos para gestionar los jugadores en la BD
}
