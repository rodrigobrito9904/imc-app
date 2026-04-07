
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IMCServiceTest {

    IMCService service = new IMCService();

    @Test
    void deveCalcularIMC() {
        double imc = service.calcularIMC(70, 1.75);
        assertEquals(22.86, imc, 0.1);
    }

    @Test
    void deveClassificarNormal() {
        assertEquals("Peso normal", service.classificarIMC(22));
    }

    @Test
    void deveClassificarObesidade() {
        assertEquals("Obesidade", service.classificarIMC(35));
    }

    @Test
    void deveLancarErro() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.calcularIMC(0, 1.75);
        });
    }
}
