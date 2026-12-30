package pt.ipt.eda.biginteiro;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes unitários da Parte 1 (Xico): construtores, exceções, conversões,
 * comparações, abs/negar e aritmética aditiva (add/sub).
 */
class BigInteiroPart1Test {

    @Test
    void constantesEExcecaoEstaoDisponiveis() {
        assertNotNull(BigInteiro.ZERO);
        assertNotNull(BigInteiro.UM);
        assertNotNull(BigInteiro.DOIS);
        assertNotNull(BigInteiro.DEZ);

        assertEquals("0", BigInteiro.ZERO.toString());
        assertEquals("1", BigInteiro.UM.toString());
        assertEquals("2", BigInteiro.DOIS.toString());
        assertEquals("10", BigInteiro.DEZ.toString());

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

        for (String texto : invalidos) {
            assertThrows(InteiroNaoValido.class, () -> new BigInteiro(texto),
                    "Deveria lançar InteiroNaoValido para: " + texto);
        }
    }

    @Test
    void absDevolveValorAbsolutoSemAlterarOriginal() {
        BigInteiro negativo = new BigInteiro("-12345678901234567890");
        BigInteiro absoluto = negativo.abs();

        assertEquals("12345678901234567890", absoluto.toString());
        assertEquals("-12345678901234567890", negativo.toString());
        assertEquals("42", new BigInteiro("42").abs().toString());
        assertEquals("0", BigInteiro.ZERO.abs().toString());
    }

    @Test
    void negarInverteSinalSemAlterarOriginal() {
        BigInteiro positivo = new BigInteiro("98765432109876543210");
        BigInteiro negado = positivo.negar();

        assertEquals("-98765432109876543210", negado.toString());
        assertEquals("98765432109876543210", positivo.toString());
        assertEquals("98765432109876543210", negado.negar().toString());
        assertEquals("0", BigInteiro.ZERO.negar().toString());
    }

    @Test
    void obterSinalDevolveMenosUmZeroOuUm() {
        assertEquals(-1, new BigInteiro("-1").obterSinal());
        assertEquals(-1, new BigInteiro("-999999999999999999999").obterSinal());
        assertEquals(0, BigInteiro.ZERO.obterSinal());
        assertEquals(0, new BigInteiro("-000").obterSinal());
        assertEquals(1, new BigInteiro("1").obterSinal());
        assertEquals(1, new BigInteiro("999999999999999999999").obterSinal());
    }

    @Test
    void eZeroIdentificaZeroCorretamente() {
        assertTrue(BigInteiro.ZERO.eZero());
        assertTrue(new BigInteiro().eZero());
        assertTrue(new BigInteiro("-0000").eZero());
        assertFalse(BigInteiro.UM.eZero());
        assertFalse(new BigInteiro("-1").eZero());
        assertFalse(new BigInteiro("10000000000000000000").eZero());
    }

    @Test
    void eParVerificaParidade() {
        assertTrue(BigInteiro.ZERO.ePar());
        assertTrue(BigInteiro.DOIS.ePar());
        assertTrue(new BigInteiro("-2").ePar());
        assertTrue(new BigInteiro("1000000000").ePar());
        assertTrue(new BigInteiro("-12345678901234567890").ePar());

        assertFalse(BigInteiro.UM.ePar());
        assertFalse(new BigInteiro("-1").ePar());
        assertFalse(new BigInteiro("999999999").ePar());
        assertFalse(new BigInteiro("12345678901234567891").ePar());
        assertFalse(new BigInteiro("-12345678901234567891").ePar());
    }

    @Test
    void compareToComparaSinaisETamanhosCorretamente() {
        BigInteiro negGrande = new BigInteiro("-10000000000000000000");
        BigInteiro negPequeno = new BigInteiro("-5");
        BigInteiro zero = new BigInteiro("-000");
        BigInteiro posPequeno = new BigInteiro("5");
        BigInteiro posGrande = new BigInteiro("10000000000000000000");

        assertTrue(negGrande.compareTo(negPequeno) < 0);
        assertTrue(negPequeno.compareTo(zero) < 0);
        assertTrue(zero.compareTo(posPequeno) < 0);
        assertTrue(posPequeno.compareTo(posGrande) < 0);

        assertTrue(posGrande.compareTo(posPequeno) > 0);
        assertTrue(negPequeno.compareTo(negGrande) > 0);

        assertEquals(0, zero.compareTo(BigInteiro.ZERO));
        assertEquals(0, posGrande.compareTo(new BigInteiro("0010000000000000000000")));
        assertEquals(0, negGrande.compareTo(new BigInteiro("-10000000000000000000")));

        // Mesmo número de blocos, diferença apenas no bloco menos significativo
        assertTrue(new BigInteiro("1000000001").compareTo(new BigInteiro("1000000002")) < 0);
        assertTrue(new BigInteiro("-1000000001").compareTo(new BigInteiro("-1000000002")) > 0);

        assertThrows(NullPointerException.class, () -> posPequeno.compareTo(null));
    }

    @Test
    void minimoEMaximoDevolvemValorCorreto() {
        BigInteiro a = new BigInteiro("-500000000000");
        BigInteiro b = new BigInteiro("500000000000");

        assertEquals(a, a.minimo(b));
        assertEquals(a, b.minimo(a));
        assertEquals(b, a.maximo(b));
        assertEquals(b, b.maximo(a));
        assertEquals(BigInteiro.ZERO, BigInteiro.ZERO.minimo(new BigInteiro("0")));
        assertEquals(BigInteiro.ZERO, BigInteiro.ZERO.maximo(new BigInteiro("-0")));

        assertThrows(NullPointerException.class, () -> a.minimo(null));
        assertThrows(NullPointerException.class, () -> a.maximo(null));
    }

    @Test
    void equalsEHashCodeRespeitamContrato() {
        BigInteiro a = new BigInteiro("12345678901234567890");
        BigInteiro b = new BigInteiro("00012345678901234567890");
        BigInteiro c = new BigInteiro("-12345678901234567890");

        assertEquals(a, a);
        assertEquals(a, b);
        assertEquals(b, a);
        assertEquals(a.hashCode(), b.hashCode());

        assertEquals(BigInteiro.ZERO, new BigInteiro("-000"));
        assertEquals(BigInteiro.ZERO.hashCode(), new BigInteiro("-000").hashCode());

        assertNotEquals(a, c);
        assertNotEquals(a, null);
        assertNotEquals(a, "12345678901234567890");
        assertNotEquals(BigInteiro.DEZ, Integer.valueOf(10));
    }

    @Test
    void addComTodasCombinacoesDeSinais() {
        BigInteiro a = new BigInteiro("15000000000");
        BigInteiro b = new BigInteiro("25000000000");

        assertEquals("40000000000", a.add(b).toString());
        assertEquals("-40000000000", a.negar().add(b.negar()).toString());
        assertEquals("-10000000000", a.add(b.negar()).toString());
        assertEquals("10000000000", a.negar().add(b).toString());
        assertEquals(BigInteiro.ZERO, a.add(a.negar()));
        assertEquals(a, a.add(BigInteiro.ZERO));
        assertEquals(a, BigInteiro.ZERO.add(a));

        assertThrows(NullPointerException.class, () -> a.add(null));
    }

    @Test
    void subComTodasCombinacoesDeSinais() {
        BigInteiro a = new BigInteiro("15000000000");
        BigInteiro b = new BigInteiro("25000000000");

        assertEquals("-10000000000", a.sub(b).toString());
        assertEquals("10000000000", b.sub(a).toString());
        assertEquals("40000000000", a.sub(b.negar()).toString());
        assertEquals("-40000000000", a.negar().sub(b).toString());
        assertEquals("10000000000", a.negar().sub(b.negar()).toString());
        assertEquals(BigInteiro.ZERO, a.sub(a));
        assertEquals(a.negar(), BigInteiro.ZERO.sub(a));

        assertThrows(NullPointerException.class, () -> a.sub(null));
    }

    @Test
    void addESubComTransporteEEmprestimoEmCascata() {
        BigInteiro noves = new BigInteiro("999999999999999999999999999");
        BigInteiro potencia = new BigInteiro("1000000000000000000000000000");

        assertEquals(potencia, noves.add(BigInteiro.UM));
        assertEquals(noves, potencia.sub(BigInteiro.UM));
        assertEquals("1", new BigInteiro("1000000000000000000").sub(new BigInteiro("999999999999999999")).toString());
        assertEquals("-1", new BigInteiro("999999999999999999").sub(new BigInteiro("1000000000000000000")).toString());
    }

    @Test
    void addESubValidadosContraBigIntegerComNumerosAleatorios() {
        Random aleatorio = new Random(42);
        for (int i = 0; i < 200; i++) {
            int bitsA = 1 + aleatorio.nextInt(250);
            int bitsB = 1 + aleatorio.nextInt(250);
            BigInteger refA = new BigInteger(bitsA, aleatorio);
            BigInteger refB = new BigInteger(bitsB, aleatorio);
            if (aleatorio.nextBoolean()) {
                refA = refA.negate();
            }
            if (aleatorio.nextBoolean()) {
                refB = refB.negate();
            }

            BigInteiro meuA = new BigInteiro(refA.toString());
            BigInteiro meuB = new BigInteiro(refB.toString());

            assertEquals(refA.add(refB).toString(), meuA.add(meuB).toString());
            assertEquals(refA.subtract(refB).toString(), meuA.sub(meuB).toString());
        }
    }

    @Test
    void construtorLongEValorDeConvertemCorretamente() {
        assertEquals("0", new BigInteiro(0L).toString());
        assertEquals("42", new BigInteiro(42L).toString());
        assertEquals("-42", new BigInteiro(-42L).toString());
        assertEquals(String.valueOf(Integer.MIN_VALUE), new BigInteiro(Integer.MIN_VALUE).toString());
        assertEquals(String.valueOf(Integer.MAX_VALUE), new BigInteiro(Integer.MAX_VALUE).toString());
        assertEquals(String.valueOf(Long.MIN_VALUE), new BigInteiro(Long.MIN_VALUE).toString());
        assertEquals(String.valueOf(Long.MAX_VALUE), new BigInteiro(Long.MAX_VALUE).toString());

        assertSame(BigInteiro.ZERO, BigInteiro.valorDe(0L));
        assertSame(BigInteiro.UM, BigInteiro.valorDe(1L));
        assertSame(BigInteiro.DOIS, BigInteiro.valorDe(2L));
        assertSame(BigInteiro.DEZ, BigInteiro.valorDe(10L));
        assertEquals(new BigInteiro("-9223372036854775808"), BigInteiro.valorDe(Long.MIN_VALUE));
    }

    @Test
    void intValueConverteNosLimitesELancaExcecaoFora() {
        assertEquals(0, BigInteiro.ZERO.intValue());
        assertEquals(42, new BigInteiro("42").intValue());
        assertEquals(-42, new BigInteiro("-42").intValue());
        assertEquals(Integer.MIN_VALUE, new BigInteiro(String.valueOf(Integer.MIN_VALUE)).intValue());
        assertEquals(Integer.MAX_VALUE, new BigInteiro(String.valueOf(Integer.MAX_VALUE)).intValue());

        assertThrows(InteiroNaoValido.class, () -> new BigInteiro("2147483648").intValue());
        assertThrows(InteiroNaoValido.class, () -> new BigInteiro("-2147483649").intValue());
        assertThrows(InteiroNaoValido.class, () -> new BigInteiro("999999999999999999999").intValue());
    }

    @Test
    void longValueConverteNosLimitesELancaExcecaoFora() {
        assertEquals(0L, BigInteiro.ZERO.longValue());
        assertEquals(1234567890123L, new BigInteiro("1234567890123").longValue());
        assertEquals(-1234567890123L, new BigInteiro("-1234567890123").longValue());
        assertEquals(Long.MIN_VALUE, new BigInteiro(String.valueOf(Long.MIN_VALUE)).longValue());
        assertEquals(Long.MIN_VALUE + 1, new BigInteiro(String.valueOf(Long.MIN_VALUE + 1)).longValue());
        assertEquals(Long.MAX_VALUE, new BigInteiro(String.valueOf(Long.MAX_VALUE)).longValue());

        assertThrows(InteiroNaoValido.class, () -> new BigInteiro("9223372036854775808").longValue());
        assertThrows(InteiroNaoValido.class, () -> new BigInteiro("-9223372036854775809").longValue());
        assertThrows(InteiroNaoValido.class, () -> new BigInteiro("1000000000000000000000000000").longValue());
    }
}
