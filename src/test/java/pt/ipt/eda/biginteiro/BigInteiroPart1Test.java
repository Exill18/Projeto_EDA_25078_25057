package pt.ipt.eda.biginteiro;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Testes unitários da Parte 1 (Xico): construtores, exceções, conversões,
 * comparações, abs/negate e aritmética aditiva (add/sub).
 */
class BigInteiroPart1Test {

    @Test
    void constantesEExcecaoEstaoDisponiveis() {
        assertNotNull(BigInteiro.ZERO);
        assertNotNull(BigInteiro.ONE);
        assertNotNull(BigInteiro.TWO);
        assertNotNull(BigInteiro.TEN);

        assertThrows(InteiroNaoValido.class, () -> {
            throw new InteiroNaoValido("Valor inválido");
        });
    }

    @Test
    @Disabled("Por implementar na Parte 1 (Xico)")
    void testesParte1PorImplementar() {
        // TODO (Parte 1 - Xico):
        // - BigInteiro(), BigInteiro(String) válidos e inválidos, BigInteiro(long), valueOf(long)
        // - toString() incluindo blocos internos com zeros (ex.: "1000000001")
        // - intValue() e longValue() nos limites exatos e ±1 fora do limite
        // - compareTo(), equals(), hashCode(), min(), max()
        // - abs(), negate(), signum(), isZero(), isEven()
        // - add() e sub() (sinais, carry/borrow em cascata, números grandes e null)
    }
}
