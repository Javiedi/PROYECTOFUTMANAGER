package PROYECTOFUTMANAGER;

import PROYECTOFUTMANAGER.Entidades.CartaFut;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FutAppTests {

    @Test
    public void testCalculoMediaCarta() {
        // Simulamos una carta con notas específicas
        CartaFut carta = new CartaFut();
        carta.setRitmo(90);
        carta.setTiro(80);
        carta.setPase(85);
        carta.setRegate(88);
        carta.setDefensa(50);
        carta.setFisico(75);

        // Calculamos la media aritmética (Suma / 6)
        int sumaAtributos = carta.getRitmo() + carta.getTiro() + carta.getPase()
                + carta.getRegate() + carta.getDefensa() + carta.getFisico();
        int mediaCalculada = (int) Math.round(sumaAtributos / 6.0);

        // Verificamos que el resultado esperado sea exactamente 78
        assertEquals(78, mediaCalculada, "El cálculo matemático de la media global falló.");
    }
}