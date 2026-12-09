package es.usal.prograiii.ejemplomaven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class PersonaTest {
    @Test
    void testFromString() {
        String cadena = "60,150,Paco";
        Persona p =  Persona.fromString(cadena);

        assertNotNull(p);
        assertEquals(60, p.getPeso());
        assertEquals(150, p.getAltura());
        assertEquals("Paco", p.getNombre());
    }

    @Test
    void testFromString_exeption() {
        String cadena="";
        assertThrows(IllegalArgumentException.class,
            ()-> Persona.fromString(cadena));
    }
}
