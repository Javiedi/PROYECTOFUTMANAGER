package PROYECTOFUTMANAGER.Repositorio;

import PROYECTOFUTMANAGER.Entidades.Equipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoRepositorio extends JpaRepository<Equipo, Long> {

    // Aquí ya tenemos gratis los métodos para buscar, guardar y borrar equipos

    /**
     * Carga todos los equipos con sus jugadores y cartas FUT en una sola consulta SQL.
     * Usando JOIN FETCH evitamos el problema N+1: sin esto, JPA haría 1 consulta por
     * equipo para cargar los jugadores y otra por jugador para cargar la carta.
     * DISTINCT evita duplicados causados por el JOIN.
     */
    @Query("SELECT DISTINCT e FROM Equipo e LEFT JOIN FETCH e.jugadores j LEFT JOIN FETCH j.cartaFUT")
    List<Equipo> findAllWithJugadoresAndCartas();
}