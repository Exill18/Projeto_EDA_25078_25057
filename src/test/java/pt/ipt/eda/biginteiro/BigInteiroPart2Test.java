package pt.ipt.eda.biginteiro;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Testes unitários da Parte 2 (Xaves): mul, div, mod, pow, potenciaModular, isPrime,
 * mdc, mmc, fatorial e fuzzing controlado contra java.math.BigInteger.
 */
class BigInteiroPart2Test {

    @Test
    @Disabled("Por implementar na Parte 2 (Xaves)")
    void testesParte2PorImplementar() {
        // TODO (Parte 2 - Xaves):
        // - mul() (sinais, 0, 1, -1, múltiplos blocos, números grandes)
        // - div() e mod() (zero, |a|<|b|, 1 bloco e vários blocos, identidade a == (a/b)*b + (a%b))
        // - pow() (0^0, 0^5, negativos, expoente negativo -> ArithmeticException)
        // - potenciaModular()
        // - isPrime() (negativos, 0, 1, primos, compostos, Carmichael, primos > 18 e > 30 dígitos)
        // - mdc(), mmc(), fatorial()
        // - Fuzzing com semente fixa (new Random(42)) comparando com java.math.BigInteger
    }
}
