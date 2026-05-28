package Util;

import org.junit.Test;
import static org.junit.Assert.*;

public class ValidadorTest {

    @Test
    public void testValidarCPF() {

        String cpf = "12345678901";

        boolean result = Validador.validarCPF(cpf);

        assertTrue(result);
    }
}
