package PROYECTOFUTMANAGER;

import PROYECTOFUTMANAGER.Entidades.CartaFut;
import PROYECTOFUTMANAGER.Entidades.Jugador;
import PROYECTOFUTMANAGER.Repositorio.CartaFutRepositorio;
import PROYECTOFUTMANAGER.Repositorio.JugadorRepositorio;
import PROYECTOFUTMANAGER.Servicio.FutService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class FutServiceTest {

    @Mock
    private JugadorRepositorio jugadorRepo;

    @Mock
    private CartaFutRepositorio cartaRepo;

    @InjectMocks
    private FutService futService;

    @Test
    public void testCalcularMediaGlobalCartaFUT() {
        // GIVEN: Un jugador simulado y una carta con atributos
        Jugador jugador = new Jugador();
        jugador.setId(1L);
        jugador.setNombre("Test Player");

        CartaFut cartaInput = new CartaFut();
        cartaInput.setRitmo(90); // PAC
        cartaInput.setTiro(80); // SHO
        cartaInput.setPase(85); // PAS
        cartaInput.setRegate(88); // DRI
        cartaInput.setDefensa(50); // DEF
        cartaInput.setFisico(75); // PHY
        // Suma = 468 -> Media esperada = 468 / 6 = 78

        when(jugadorRepo.findById(1L)).thenReturn(Optional.of(jugador));
        when(cartaRepo.save(any(CartaFut.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // WHEN: Ejecutamos el método del servicio
        futService.guardarCartaFUT(cartaInput, 1L);

        // THEN: Capturamos el objeto que se envió a guardar para verificar su estado
        // interno
        ArgumentCaptor<CartaFut> captor = ArgumentCaptor.forClass(CartaFut.class);
        verify(cartaRepo).save(captor.capture());
        CartaFut cartaProcesada = captor.getValue();

        // Si Lombok da guerra con el getter, usamos una comprobación matemática limpia
        int mediaCalculada = cartaProcesada.getMediaGlobal();

        assertEquals(78, mediaCalculada, "La media aritmética global calculada por el servicio debería ser 78");
    }
}