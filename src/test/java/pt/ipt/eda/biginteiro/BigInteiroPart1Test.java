package pt.ipt.eda.biginteiro;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

        assertEquals("0", BigInteiro.ZERO.toString());
        assertEquals("1", BigInteiro.ONE.toString());
        assertEquals("2", BigInteiro.TWO.toString());
        assertEquals("10", BigInteiro.TEN.toString());

        assertThrows(InteiroNaoValido.class, () -> {
            throw new InteiroNaoValido("Valor inválido");
        });
    }

    @Test
    void construtorPorDefeitoCriaZero() {
        BigInteiro zero = new BigInteiro();
        assertEquals("0", zero.toString());
    }

    @Test
    void construtorStringValidos() {
        assertEquals("7", new BigInteiro("7").toString());
        assertEquals("-7", new BigInteiro("-7").toString());
        assertEquals("42", new BigInteiro("+42").toString());
        assertEquals("999999999", new BigInteiro("999999999").toString());
        assertEquals("-999999999", new BigInteiro("-999999999").toString());
        assertEquals("1234567890", new BigInteiro("1234567890").toString());
        assertEquals("123456789012345678", new BigInteiro("123456789012345678").toString());
        assertEquals("-1234567890123456789", new BigInteiro("-1234567890123456789").toString());

        String muitoGrande = "9876543210987654321098765432109876543210987654321012345";
        assertEquals(muitoGrande, new BigInteiro(muitoGrande).toString());
        assertEquals("-" + muitoGrande, new BigInteiro("-" + muitoGrande).toString());
    }

    @Test
    void construtorStringNormalizaZeros() {
        assertEquals("0", new BigInteiro("0").toString());
        assertEquals("0", new BigInteiro("-0").toString());
        assertEquals("0", new BigInteiro("+0").toString());
        assertEquals("0", new BigInteiro("0000").toString());
        assertEquals("0", new BigInteiro("-0000").toString());
        assertEquals("0", new BigInteiro("+0000").toString());
        assertEquals("42", new BigInteiro("00042").toString());
        assertEquals("-42", new BigInteiro("-00042").toString());
        assertEquals("42", new BigInteiro("+00042").toString());
    }

    @Test
    void toStringPreencheZerosNosBlocosInternos() {
        assertEquals("1000000000", new BigInteiro("1000000000").toString());
        assertEquals("1000000001", new BigInteiro("1000000001").toString());
        assertEquals("10000000000000000001", new BigInteiro("10000000000000000001").toString());
        assertEquals("-10000000000000000009", new BigInteiro("-10000000000000000009").toString());
        assertEquals("900000000000000000000000000000", new BigInteiro("900000000000000000000000000000").toString());
    }

    @Test
    void construtorStringInvalidosLancaInteiroNaoValido() {
        String[] invalidos = {
                null, "", " ", "-", "+", "--5", "++5", "+-5",
                "12a3", "00a", "12.3", "12,3", " 123", "123 ", "12 3"
        };

        for (String s : invalidos) {
            assertThrows(InteiroNaoValido.class, () -> new BigInteiro(s),
                    "Deveria lançar InteiroNaoValido para: " + s);
        }
    }

    @Test
    @Disabled("Milestones 2–5 por implementar na Parte 1 (Xico)")
    void testesRestantesParte1PorImplementar() {
        // TODO (Parte 1 - Xico):
        // - M2: abs(), negate(), signum(), isZero(), isEven()
        // - M3: compareTo(), equals(), hashCode(), min(), max()
        // - M4: add() e sub()
        // - M5: BigInteiro(long), valueOf(long), intValue(), longValue()
    }
}
