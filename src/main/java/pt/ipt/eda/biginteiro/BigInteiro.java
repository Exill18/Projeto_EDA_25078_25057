package pt.ipt.eda.biginteiro;

import java.util.Arrays;

/**
 * Representação imutável de um número inteiro com sinal e precisão arbitrária.
 *
 * <p>A magnitude é armazenada num array de {@code int} em base {@code 1_000_000_000} (10^9)
 * em ordem <em>little-endian</em> ({@code digits[0]} corresponde aos 9 dígitos menos significativos).
 * O sinal é armazenado em {@code sign} ({@code -1} negativo, {@code 0} zero, {@code 1} positivo).</p>
 *
 * <p>Invariantes internos:</p>
 * <ul>
 *     <li>O valor zero é sempre representado por {@code sign == 0} e {@code digits = {0}}.</li>
 *     <li>Para {@code sign != 0}, o último elemento {@code digits[digits.length - 1]} é sempre maior que 0.</li>
 *     <li>Cada elemento {@code digits[i]} está sempre no intervalo {@code [0, 999_999_999]}.</li>
 * </ul>
 */
public final class BigInteiro implements Comparable<BigInteiro> {

    /** Base numérica interna (10^9). */
    private static final int BASE = 1_000_000_000;

    /** Número de dígitos decimais armazenados por cada bloco da base. */
    private static final int BASE_DIGITS = 9;

    /** Constante com o valor {@code 0}. */
    public static final BigInteiro ZERO = new BigInteiro(new int[]{0}, 0);

    /** Constante com o valor {@code 1}. */
    public static final BigInteiro ONE = new BigInteiro(new int[]{1}, 1);

    /** Constante com o valor {@code 2}. */
    public static final BigInteiro TWO = new BigInteiro(new int[]{2}, 1);

    /** Constante com o valor {@code 10}. */
    public static final BigInteiro TEN = new BigInteiro(new int[]{10}, 1);

    /** Magnitude em base 10^9, ordem little-endian. */
    private final int[] digits;

    /** Sinal: {@code -1} (negativo), {@code 0} (zero) ou {@code 1} (positivo). */
    private final int sign;

    /**
     * Construtor interno que normaliza automaticamente zeros à esquerda e garante os invariantes.
     *
     * @param digits magnitude em base 10^9 (little-endian)
     * @param sign   sinal pretendido ({@code -1}, {@code 0} ou {@code 1})
     */
    private BigInteiro(int[] digits, int sign) {
        int[] normalized = trimLeadingZeros(digits);
        if (normalized.length == 1 && normalized[0] == 0) {
            this.digits = new int[]{0};
            this.sign = 0;
        } else {
            this.digits = normalized;
            this.sign = sign < 0 ? -1 : 1;
        }
    }

    // =========================================================================
    // === PARTE 1 (Xico) — Núcleo, Conversões, Comparações e Aditiva        ===
    // =========================================================================

    /**
     * Construtor por defeito que cria um {@code BigInteiro} com o valor {@code 0}.
     */
    public BigInteiro() {
        // TODO (Parte 1 - Xico): inicializar com 0 (sign = 0, digits = {0})
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): BigInteiro()");
    }

    /**
     * Cria um {@code BigInteiro} a partir de uma {@link String} decimal.
     * Aceita sinal opcional {@code '-'} ou {@code '+'} apenas na primeira posição.
     *
     * @param val representação decimal do número inteiro
     * @throws InteiroNaoValido se {@code val} for {@code null}, vazia ou não representar um inteiro válido
     */
    public BigInteiro(String val) {
        // TODO (Parte 1 - Xico): validar string, ler sinal, ignorar zeros à esquerda e preencher blocos de 9 dígitos
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): BigInteiro(String)");
    }

    /**
     * Cria um {@code BigInteiro} a partir de um valor {@code long}.
     *
     * @param val valor inteiro de 64 bits
     */
    public BigInteiro(long val) {
        // TODO (Parte 1 - Xico): converter long (incluindo Long.MIN_VALUE) para base 10^9
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): BigInteiro(long)");
    }

    /**
     * Devolve um {@code BigInteiro} com o valor especificado.
     *
     * @param val valor inteiro de 64 bits
     * @return instância de {@code BigInteiro} correspondente a {@code val}
     */
    public static BigInteiro valueOf(long val) {
        // TODO (Parte 1 - Xico): reutilizar constantes ZERO/ONE/TWO/TEN quando aplicável
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): valueOf(long)");
    }

    /**
     * Devolve o valor absoluto deste número.
     *
     * @return {@code |this|}
     */
    public BigInteiro abs() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): abs()");
    }

    /**
     * Devolve um {@code BigInteiro} com o sinal simétrico deste número.
     *
     * @return {@code -this}
     */
    public BigInteiro negate() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): negate()");
    }

    /**
     * Devolve a função sinal deste número.
     *
     * @return {@code -1} se negativo, {@code 0} se zero ou {@code 1} se positivo
     */
    public int signum() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): signum()");
    }

    /**
     * Indica se este número é igual a zero.
     *
     * @return {@code true} se {@code this == 0}, {@code false} caso contrário
     */
    public boolean isZero() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): isZero()");
    }

    /**
     * Indica se este número é par.
     *
     * @return {@code true} se {@code this} for par, {@code false} caso contrário
     */
    public boolean isEven() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): isEven()");
    }

    /**
     * Calcula a soma {@code this + val}.
     *
     * @param val operando a somar
     * @return resultado da soma
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro add(BigInteiro val) {
        // TODO (Parte 1 - Xico): Objects.requireNonNull(val) e tratar sinais com addMagnitude/subMagnitude
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): add(BigInteiro)");
    }

    /**
     * Calcula a subtração {@code this - val}.
     *
     * @param val operando a subtrair
     * @return resultado da subtração
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro sub(BigInteiro val) {
        // TODO (Parte 1 - Xico): Objects.requireNonNull(val) e reutilizar this.add(val.negate())
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): sub(BigInteiro)");
    }

    /**
     * Compara este número com {@code val}.
     *
     * @param val número a comparar
     * @return valor negativo se {@code this < val}, {@code 0} se iguais, positivo se {@code this > val}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    @Override
    public int compareTo(BigInteiro val) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): compareTo(BigInteiro)");
    }

    /**
     * Devolve o menor entre este número e {@code val}.
     *
     * @param val número a comparar
     * @return {@code min(this, val)}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro min(BigInteiro val) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): min(BigInteiro)");
    }

    /**
     * Devolve o maior entre este número e {@code val}.
     *
     * @param val número a comparar
     * @return {@code max(this, val)}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro max(BigInteiro val) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): max(BigInteiro)");
    }

    /**
     * Verifica igualdade de valor com outro objeto.
     *
     * @param x objeto a comparar
     * @return {@code true} se {@code x} for um {@code BigInteiro} com o mesmo valor
     */
    @Override
    public boolean equals(Object x) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): equals(Object)");
    }

    /**
     * Devolve o código de dispersão consistente com {@link #equals(Object)}.
     *
     * @return hash code deste número
     */
    @Override
    public int hashCode() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): hashCode()");
    }

    /**
     * Converte este número para {@code int}, se estiver no intervalo
     * {@code [Integer.MIN_VALUE, Integer.MAX_VALUE]}.
     *
     * @return valor como {@code int}
     * @throws InteiroNaoValido se o valor não couber num {@code int}
     */
    public int intValue() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): intValue()");
    }

    /**
     * Converte este número para {@code long}, se estiver no intervalo
     * {@code [Long.MIN_VALUE, Long.MAX_VALUE]}.
     *
     * @return valor como {@code long}
     * @throws InteiroNaoValido se o valor não couber num {@code long}
     */
    public long longValue() {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): longValue()");
    }

    /**
     * Devolve a representação decimal deste número como {@link String}.
     *
     * @return representação decimal sem zeros à esquerda
     */
    @Override
    public String toString() {
        // TODO (Parte 1 - Xico): atenção ao preenchimento com zeros à esquerda até 9 dígitos nos blocos internos
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): toString()");
    }

    // =========================================================================
    // === PARTE 2 (Xaves) — Multiplicativa, Teoria dos Números              ===
    // =========================================================================

    /**
     * Calcula o produto {@code this * val} usando multiplicação escolar em base 10^9.
     *
     * @param val multiplicando
     * @return resultado da multiplicação
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro mul(BigInteiro val) {
        Objects.requireNonNull(val, "O multiplicando não pode ser null.");

        if (this.sinal == 0 || val.sinal == 0) {
            return ZERO;
        }

        if (this.digitos.length == 1 && this.digitos[0] == 1) {
            return this.sinal > 0 ? val : val.negar();
        }
        if (val.digitos.length == 1 && val.digitos[0] == 1) {
            return val.sinal > 0 ? this : this.negar();
        }

        int n = this.digitos.length;
        int m = val.digitos.length;
        int[] resultado = new int[n + m];

        for (int i = 0; i < n; i++) {
            long a = this.digitos[i];
            if (a == 0) {
                continue; 
            }

            long carry = 0;
            for (int j = 0; j < m; j++) {
                
                long prod = a * val.digitos[j] + resultado[i + j] + carry;
                resultado[i + j] = (int) (prod % BASE);
                carry = prod / BASE;
            }

            resultado[i + m] = (int) carry;
        }

        int sinalResultado = this.sinal * val.sinal;
        return new BigInteiro(resultado, sinalResultado);
    }

    /**
     * Calcula o quociente inteiro de {@code this / val}.
     *
     * @param val divisor
     * @return quociente inteiro truncado em direção a zero
     * @throws NullPointerException se {@code val} for {@code null}
     * @throws ArithmeticException  se {@code val} for zero
     */
    public BigInteiro div(BigInteiro val) {
        // TODO (Parte 2 - Xaves): delegar em divMod(val)[0]
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): div(BigInteiro)");
    }

    /**
     * Calcula o resto da divisão inteira (com o sinal do dividendo, como o operador {@code %} do Java).
     * Garante a identidade {@code a == (a.div(b)).mul(b).add(a.mod(b))}.
     *
     * @param val divisor
     * @return resto da divisão inteira
     * @throws NullPointerException se {@code val} for {@code null}
     * @throws ArithmeticException  se {@code val} for zero
     */
    public BigInteiro mod(BigInteiro val) {
        // TODO (Parte 2 - Xaves): delegar em divMod(val)[1]
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): mod(BigInteiro)");
    }

    /**
     * Calcula a potência {@code this^expoente} por exponenciação binária rápida.
     *
     * @param expoente expoente não negativo
     * @return resultado da potenciação ({@code 0^0 == 1})
     * @throws ArithmeticException se {@code expoente < 0}
     */
    public BigInteiro pow(int expoente) {
        if (expoente < 0) {
            throw new ArithmeticException("Expoente negativo: " + expoente);
        }

        // Casos base (inclui 0^0 == 1, igual a java.math.BigInteger.pow).
        if (expoente == 0) {
            return UM;
        }
        if (expoente == 1) {
            return this;
        }
        if (this.sinal == 0) {
            return ZERO;
        }
        // 1^e = 1; (-1)^e = 1 se e par, -1 se e ímpar.
        if (this.digitos.length == 1 && this.digitos[0] == 1) {
            return (this.sinal > 0 || expoente % 2 == 0) ? UM : this;
        }

        BigInteiro resultado = UM;
        BigInteiro base = this;
        int exp = expoente;

        while (exp > 0) {
            if ((exp & 1) == 1) {
                resultado = resultado.mul(base);
            }
            exp >>= 1; // equivalente a exp /= 2

            if (exp > 0) {
                base = base.mul(base);
            }
        }

        return resultado;
    }

    /**
     * Calcula a exponenciação modular {@code this^exp mod mod}.
     *
     * @param exp expoente não negativo
     * @param mod módulo estritamente positivo
     * @return resultado de {@code (this^exp) mod mod}
     * @throws NullPointerException se {@code exp} ou {@code mod} forem {@code null}
     * @throws ArithmeticException  se {@code exp < 0} ou {@code mod <= 0}
     */
    public BigInteiro modPow(BigInteiro exp, BigInteiro mod) {
        // TODO (Parte 2 - Xaves): reutilizado por Miller-Rabin em isPrime()
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): modPow(BigInteiro, BigInteiro)");
    }

    /**
     * Verifica se este número é primo.
     * Estratégia híbrida: crivo rápido (primos até 97), divisão {@code 6k ± 1} até {@code 10^12}
     * e teste probabilístico de Miller-Rabin (20 rondas) para valores maiores.
     *
     * @return {@code true} se for primo (ou provavelmente primo acima de {@code 10^12}), {@code false} caso contrário
     */
    public boolean isPrime() {
        // TODO (Parte 2 - Xaves): 3 camadas (primos até 97, 6k±1 até 10^12, Miller-Rabin 20 rondas)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): isPrime()");
    }

    /**
     * Calcula o máximo divisor comum entre {@code this} e {@code val} (algoritmo de Euclides).
     *
     * @param val segundo operando
     * @return {@code gcd(|this|, |val|)}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro gcd(BigInteiro val) {
        // TODO (Parte 2 - Xaves): algoritmo de Euclides
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): gcd(BigInteiro)");
    }

    /**
     * Calcula o mínimo múltiplo comum entre {@code this} e {@code val}.
     *
     * @param val segundo operando
     * @return {@code lcm(|this|, |val|)} (ou {@code 0} se algum operando for {@code 0})
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro lcm(BigInteiro val) {
        // TODO (Parte 2 - Xaves): (|this| / gcd(this, val)) * |val|
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): lcm(BigInteiro)");
    }

    /**
     * Calcula o fatorial de {@code n} ({@code n!}).
     *
     * @param n inteiro não negativo
     * @return {@code n!}
     * @throws IllegalArgumentException se {@code n < 0}
     */
    public static BigInteiro factorial(int n) {
        // TODO (Parte 2 - Xaves)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): factorial(int)");
    }

    // =========================================================================
    // === Métodos Auxiliares Internos                                       ===
    // =========================================================================

    /**
     * Remove blocos {@code 0} à esquerda (final do array em ordem little-endian),
     * preservando pelo menos um elemento ({@code {0}} para zero).
     *
     * @param arr array de blocos
     * @return array normalizado sem zeros à esquerda
     */
    private static int[] trimLeadingZeros(int[] arr) {
        int last = arr.length - 1;
        while (last > 0 && arr[last] == 0) {
            last--;
        }
        if (last == arr.length - 1) {
            return arr;
        }
        return Arrays.copyOf(arr, last + 1);
    }

    /**
     * Compara duas magnitudes positivas/zero em base 10^9 (little-endian).
     *
     * @return negativo se {@code a < b}, {@code 0} se iguais, positivo se {@code a > b}
     */
    private static int compareMagnitude(int[] a, int[] b) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): compareMagnitude");
    }

    /**
     * Soma duas magnitudes em base 10^9 (little-endian).
     */
    private static int[] addMagnitude(int[] a, int[] b) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): addMagnitude");
    }

    /**
     * Subtrai duas magnitudes em base 10^9 (little-endian). Pré-condição: {@code a >= b}.
     */
    private static int[] subMagnitude(int[] a, int[] b) {
        // TODO (Parte 1 - Xico)
        throw new UnsupportedOperationException("Por implementar (Parte 1 - Xico): subMagnitude");
    }

    /**
     * Calcula simultaneamente o quociente e o resto de {@code this / val}.
     * Atalho O(n) para divisor de 1 bloco e divisão longa com pesquisa binária no caso geral.
     *
     * @return array {@code {quociente, resto}}
     */
    private BigInteiro[] divMod(BigInteiro val) {
        // TODO (Parte 2 - Xaves)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): divMod");
    }

    /**
     * Multiplica a magnitude deste número por um inteiro no intervalo {@code [0, BASE - 1]}.
     * Útil para a pesquisa binária dentro de {@link #divMod(BigInteiro)}.
     */
    private BigInteiro mulByInt(int m) {
        if (m < 0 || m >= BASE) {
            throw new IllegalArgumentException("Multiplicador fora do intervalo [0, BASE - 1]: " + m);
        }

        if (this.sinal == 0 || m == 0) {
            return ZERO;
        }
        if (m == 1) {
            return this.abs();
        }

        int[] resultado = new int[this.digitos.length + 1];
        long carry = 0; 

        for (int i = 0; i < this.digitos.length; i++) {
           
            long prod = (long) this.digitos[i] * m + carry;

            resultado[i] = (int) (prod % BASE); 
            carry = prod / BASE;                
        }

        resultado[this.digitos.length] = (int) carry;

        return new BigInteiro(resultado, 1);
    }
}
