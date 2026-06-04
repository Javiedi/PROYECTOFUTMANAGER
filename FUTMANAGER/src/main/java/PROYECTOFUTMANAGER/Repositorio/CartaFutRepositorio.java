package PROYECTOFUTMANAGER.Repositorio;

import PROYECTOFUTMANAGER.Entidades.CartaFut;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartaFutRepositorio extends JpaRepository<CartaFut, Long> {
    // Métodos automáticos para las estadísticas de las cartas
}
