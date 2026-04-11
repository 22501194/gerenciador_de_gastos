package br.com.lili;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class GastoTest {

    @Test
    public void testCriarGasto() {
        Gasto gasto = new Gasto("Lanche", 25.50);
        assertEquals("Lanche", gasto.getDescricao());
        assertEquals(25.50, gasto.getValor());
    }

    @Test
    public void testValorNegativo() {

        Gasto gasto = new Gasto("Divida", -10.00);
        assertEquals(-10.00, gasto.getValor());
    }
    
    @Test
    public void testDescricaoVazia() {
        Gasto gasto = new Gasto("", 0.0);
        assertEquals("", gasto.getDescricao());
    }
}