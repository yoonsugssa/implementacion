import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class funcionesTest {
    @Test
    void laSumaDebeSerDiez() {
        int a = 3;
        int b = 7;
        int resultadoEsperado = 10;

        assertEquals(resultadoEsperado, funciones.funciones(a, b),
                "La suma de " + a + " y " + b + " debe ser " + resultadoEsperado);
    }
    @Test
    void pruebaSumaGeneral() {
        assertEquals(25, funciones.funciones(10, 15));
    }
}