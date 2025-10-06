package calculadora;

import equacao.Equacao;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TestEquacao {

    /**
     * 2x^2 + x - 3 = 0
     * delta=25
     * x1=1
     * x2=-3/2
     */
    @Test
    void testGetDeltaMaiorQueZero() {
        Equacao equacao = new Equacao(2.0, 1.0, -3.);
        double retornoEsperado = 25.0;
        double retornoFeito = equacao.getDelta();
        assertEquals(retornoEsperado, retornoFeito, 0.0001);
    }

    /**
     * x^2 + 14x + 49 = 0
     * delta=0
     * x1=-7
     * x2=-7
     */
    @Test
    void testGetDeltaIgualZero() {
        Equacao equacao = new Equacao(1.0, 14.0, 49.0);
        double retornoEsperado = 0.0;
        double retornoFeito = equacao.getDelta();
        assertEquals(retornoEsperado, retornoFeito, 0.0001);
    }

    /**
     * x^2 + x + 1 = 0
     * delta=-3
     * x1=NaN
     * x2=NaN
     */
    @Test
    void testGetDeltaMenorQueZero() {
        Equacao equacao = new Equacao(1.0, 1.0, 1.0);
        double retornoEsperado = -3.0;
        double retornoFeito = equacao.getDelta();
        assertEquals(retornoEsperado, retornoFeito, 0.0001);
    }

    @ParameterizedTest
    @CsvSource({
            "2.0, 1.0, -3.0, 1.0, -1.5",
            "1.0, 14.0, 49.0, -7.0, -7.0",
            "1.0, 1.0, 1.0, NaN, NaN"
    })
    void testRaizesParametrizado(double a, double b, double c, double expectedX1, double expectedX2) {
        Equacao equacao = new Equacao(a, b, c);

        double actualX1 = equacao.getRaiz1();
        assertEquals(expectedX1, actualX1, 0.0001);

        double actualX2 = equacao.getRaiz2();
        assertEquals(expectedX2, actualX2, 0.0001);
    }

}