package pt.ipt.eda.biginteiro;

import java.util.Arrays;
import java.util.Objects;

/**
 * Representação imutável de um número inteiro com sinal e precisão arbitrária.
 *
 * <p>A magnitude é armazenada num array de {@code int} em base {@code 1_000_000_000} (10^9)
 * em ordem <em>little-endian</em> ({@code digitos[0]} corresponde aos 9 dígitos menos significativos).
 * O sinal é armazenado em {@code sinal} ({@code -1} negativo, {@code 0} zero, {@code 1} positivo).</p>
 *
 * <p>Invariantes internos:</p>
 * <ul>
 *     <li>O valor zero é sempre representado por {@code sinal == 0} e {@code digitos = {0}}.</li>
 *     <li>Para {@code sinal != 0}, o último elemento {@code digitos[digitos.length - 1]} é sempre maior que 0.</li>
 *     <li>Cada elemento {@code digitos[i]} está sempre no intervalo {@code [0, 999_999_999]}.</li>
 * </ul>
 */
public final class BigInteiro implements Comparable<BigInteiro> {

    /** Base numérica interna (10^9). */
    private static final int BASE = 1_000_000_000;

    /** Número de dígitos decimais armazenados por cada bloco da base. */
    private static final int DIGITOS_BASE = 9;

    /** Constante com o valor {@code 0}. */
    public static final BigInteiro ZERO = new BigInteiro(new int[]{0}, 0);

    /** Constante com o valor {@code 1}. */
    public static final BigInteiro UM = new BigInteiro(new int[]{1}, 1);

    /** Constante com o valor {@code 2}. */
    public static final BigInteiro DOIS = new BigInteiro(new int[]{2}, 1);

    /** Constante com o valor {@code 10}. */
    public static final BigInteiro DEZ = new BigInteiro(new int[]{10}, 1);

    private static final BigInteiro MIN_INT = new BigInteiro(Integer.MIN_VALUE);
    private static final BigInteiro MAX_INT = new BigInteiro(Integer.MAX_VALUE);
    private static final BigInteiro MIN_LONG = new BigInteiro(Long.MIN_VALUE);
    private static final BigInteiro MAX_LONG = new BigInteiro(Long.MAX_VALUE);

    /** Magnitude em base 10^9, ordem little-endian. */
    private final int[] digitos;

    /** Sinal: {@code -1} (negativo), {@code 0} (zero) ou {@code 1} (positivo). */
    private final int sinal;

    /**
     * Construtor interno que normaliza automaticamente zeros à esquerda e garante os invariantes.
     *
     * @param digitos magnitude em base 10^9 (little-endian)
     * @param sinal   sinal pretendido ({@code -1}, {@code 0} ou {@code 1})
     */
    private BigInteiro(int[] digitos, int sinal) {
        int[] normalizados = removerZerosEsquerda(digitos);
        if (normalizados.length == 1 && normalizados[0] == 0) {
            this.digitos = new int[]{0};
            this.sinal = 0;
        } else {
            this.digitos = normalizados;
            this.sinal = sinal < 0 ? -1 : 1;
        }
    }

    // =========================================================================
    // === PARTE 1 (Xico) — Núcleo, Conversões, Comparações e Aditiva        ===
    // =========================================================================

    /**
     * Construtor por defeito que cria um {@code BigInteiro} com o valor {@code 0}.
     */
    public BigInteiro() {
        this.digitos = new int[]{0};
        this.sinal = 0;
    }

    /**
     * Cria um {@code BigInteiro} a partir de uma {@link String} decimal.
     * Aceita sinal opcional {@code '-'} ou {@code '+'} apenas na primeira posição.
     *
     * @param val representação decimal do número inteiro
     * @throws InteiroNaoValido se {@code val} for {@code null}, vazia ou não representar um inteiro válido
     */
    public BigInteiro(String val) {
        if (val == null || val.isEmpty()) {
            throw new InteiroNaoValido("A string não pode ser nula nem vazia.");
        }

        int indice = 0;
        int sinalLido = 1;
        char primeiro = val.charAt(0);
        if (primeiro == '-') {
            sinalLido = -1;
            indice = 1;
        } else if (primeiro == '+') {
            indice = 1;
        }

        if (indice == val.length()) {
            throw new InteiroNaoValido("Inteiro inválido (sem dígitos): " + val);
        }

        for (int i = indice; i < val.length(); i++) {
            char c = val.charAt(i);
            if (c < '0' || c > '9') {
                throw new InteiroNaoValido("Caractere inválido em inteiro: " + val);
            }
        }

        while (indice < val.length() && val.charAt(indice) == '0') {
            indice++;
        }

        if (indice == val.length()) {
            this.digitos = new int[]{0};
            this.sinal = 0;
            return;
        }

        int numDigitos = val.length() - indice;
        int numBlocos = (numDigitos + DIGITOS_BASE - 1) / DIGITOS_BASE;
        int[] digitosLidos = new int[numBlocos];

        int indiceBloco = 0;
        for (int fim = val.length(); fim > indice; fim -= DIGITOS_BASE) {
            int inicio = Math.max(indice, fim - DIGITOS_BASE);
            digitosLidos[indiceBloco++] = Integer.parseInt(val.substring(inicio, fim));
        }

        this.digitos = digitosLidos;
        this.sinal = sinalLido;
    }

    /**
     * Cria um {@code BigInteiro} a partir de um valor {@code long}.
     *
     * @param val valor inteiro de 64 bits
     */
    public BigInteiro(long val) {
        if (val == 0) {
            this.digitos = new int[]{0};
            this.sinal = 0;
            return;
        }
        if (val == Long.MIN_VALUE) {
            // -9_223_372_036_854_775_808 em base 10^9 (little-endian)
            this.digitos = new int[]{854_775_808, 223_372_036, 9};
            this.sinal = -1;
            return;
        }

        int sinalLido = val < 0 ? -1 : 1;
        long restante = Math.abs(val);
        int[] temporario = new int[3];
        int quantidade = 0;

        while (restante > 0) {
            temporario[quantidade++] = (int) (restante % BASE);
            restante /= BASE;
        }

        this.digitos = Arrays.copyOf(temporario, quantidade);
        this.sinal = sinalLido;
    }

    /**
     * Devolve um {@code BigInteiro} com o valor especificado.
     *
     * @param val valor inteiro de 64 bits
     * @return instância de {@code BigInteiro} correspondente a {@code val}
     */
    public static BigInteiro valorDe(long val) {
        if (val == 0) {
            return ZERO;
        }
        if (val == 1) {
            return UM;
        }
        if (val == 2) {
            return DOIS;
        }
        if (val == 10) {
            return DEZ;
        }
        return new BigInteiro(val);
    }

    /**
     * Devolve o valor absoluto deste número.
     *
     * @return {@code |this|}
     */
    public BigInteiro abs() {
        if (this.sinal >= 0) {
            return this;
        }
        return new BigInteiro(this.digitos, 1);
    }

    /**
     * Devolve um {@code BigInteiro} com o sinal simétrico deste número.
     *
     * @return {@code -this}
     */
    public BigInteiro negar() {
        if (this.sinal == 0) {
            return this;
        }
        return new BigInteiro(this.digitos, -this.sinal);
    }

    /**
     * Devolve o sinal deste número.
     *
     * @return {@code -1} se negativo, {@code 0} se zero ou {@code 1} se positivo
     */
    public int obterSinal() {
        return this.sinal;
    }

    /**
     * Indica se este número é igual a zero.
     *
     * @return {@code true} se {@code this == 0}, {@code false} caso contrário
     */
    public boolean eZero() {
        return this.sinal == 0;
    }

    /**
     * Indica se este número é par.
     *
     * @return {@code true} se {@code this} for par, {@code false} caso contrário
     */
    public boolean ePar() {
        return (this.digitos[0] % 2) == 0;
    }

    /**
     * Calcula a soma {@code this + val}.
     *
     * @param val operando a somar
     * @return resultado da soma
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro add(BigInteiro val) {
        Objects.requireNonNull(val, "O valor a somar não pode ser null.");
        if (this.sinal == 0) {
            return val;
        }
        if (val.sinal == 0) {
            return this;
        }
        if (this.sinal == val.sinal) {
            return new BigInteiro(somarMagnitude(this.digitos, val.digitos), this.sinal);
        }

        int comparacao = compararMagnitude(this.digitos, val.digitos);
        if (comparacao == 0) {
            return ZERO;
        }
        if (comparacao > 0) {
            return new BigInteiro(subtrairMagnitude(this.digitos, val.digitos), this.sinal);
        }
        return new BigInteiro(subtrairMagnitude(val.digitos, this.digitos), val.sinal);
    }

    /**
     * Calcula a subtração {@code this - val}.
     *
     * @param val operando a subtrair
     * @return resultado da subtração
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro sub(BigInteiro val) {
        Objects.requireNonNull(val, "O valor a subtrair não pode ser null.");
        return this.add(val.negar());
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
        Objects.requireNonNull(val, "O valor a comparar não pode ser null.");
        if (this.sinal != val.sinal) {
            return Integer.compare(this.sinal, val.sinal);
        }
        if (this.sinal == 0) {
            return 0;
        }
        int comparacao = compararMagnitude(this.digitos, val.digitos);
        return this.sinal > 0 ? comparacao : -comparacao;
    }

    /**
     * Devolve o menor entre este número e {@code val}.
     *
     * @param val número a comparar
     * @return {@code minimo(this, val)}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro minimo(BigInteiro val) {
        return this.compareTo(val) <= 0 ? this : val;
    }

    /**
     * Devolve o maior entre este número e {@code val}.
     *
     * @param val número a comparar
     * @return {@code maximo(this, val)}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro maximo(BigInteiro val) {
        return this.compareTo(val) >= 0 ? this : val;
    }

    /**
     * Verifica igualdade de valor com outro objeto.
     *
     * @param x objeto a comparar
     * @return {@code true} se {@code x} for um {@code BigInteiro} com o mesmo valor
     */
    @Override
    public boolean equals(Object x) {
        if (this == x) {
            return true;
        }
        if (!(x instanceof BigInteiro outro)) {
            return false;
        }
        return this.sinal == outro.sinal && Arrays.equals(this.digitos, outro.digitos);
    }

    /**
     * Devolve o código de dispersão consistente com {@link #equals(Object)}.
     *
     * @return hash code deste número
     */
    @Override
    public int hashCode() {
        return 31 * Integer.hashCode(this.sinal) + Arrays.hashCode(this.digitos);
    }

    /**
     * Converte este número para {@code int}, se estiver no intervalo
     * {@code [Integer.MIN_VALUE, Integer.MAX_VALUE]}.
     *
     * @return valor como {@code int}
     * @throws InteiroNaoValido se o valor não couber num {@code int}
     */
    public int intValue() {
        if (this.compareTo(MIN_INT) < 0 || this.compareTo(MAX_INT) > 0) {
            throw new InteiroNaoValido("O valor não cabe num int: " + this);
        }
        if (this.sinal == 0) {
            return 0;
        }
        long resultado = 0;
        for (int i = this.digitos.length - 1; i >= 0; i--) {
            resultado = resultado * BASE + this.digitos[i];
        }
        return (int) (this.sinal < 0 ? -resultado : resultado);
    }

    /**
     * Converte este número para {@code long}, se estiver no intervalo
     * {@code [Long.MIN_VALUE, Long.MAX_VALUE]}.
     *
     * @return valor como {@code long}
     * @throws InteiroNaoValido se o valor não couber num {@code long}
     */
    public long longValue() {
        if (this.compareTo(MIN_LONG) < 0 || this.compareTo(MAX_LONG) > 0) {
            throw new InteiroNaoValido("O valor não cabe num long: " + this);
        }
        if (this.sinal == 0) {
            return 0L;
        }
        if (this.equals(MIN_LONG)) {
            return Long.MIN_VALUE;
        }
        long resultado = 0;
        for (int i = this.digitos.length - 1; i >= 0; i--) {
            resultado = resultado * BASE + this.digitos[i];
        }
        return this.sinal < 0 ? -resultado : resultado;
    }

    /**
     * Devolve a representação decimal deste número como {@link String}.
     *
     * @return representação decimal sem zeros à esquerda
     */
    @Override
    public String toString() {
        if (this.sinal == 0) {
            return "0";
        }

        StringBuilder sb = new StringBuilder(this.digitos.length * DIGITOS_BASE + 1);
        if (this.sinal < 0) {
            sb.append('-');
        }

        int ultimo = this.digitos.length - 1;
        sb.append(this.digitos[ultimo]);

        for (int i = ultimo - 1; i >= 0; i--) {
            String bloco = Integer.toString(this.digitos[i]);
            for (int zeros = DIGITOS_BASE - bloco.length(); zeros > 0; zeros--) {
                sb.append('0');
            }
            sb.append(bloco);
        }

        return sb.toString();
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
        // TODO (Parte 2 - Xaves): multiplicação escolar O(n*m) com acumulador long
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): mul(BigInteiro)");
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
        // TODO (Parte 2 - Xaves): delegar em dividirComResto(val)[0]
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
        // TODO (Parte 2 - Xaves): delegar em dividirComResto(val)[1]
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
        // TODO (Parte 2 - Xaves): exponenciação binária rápida O(log e)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): pow(int)");
    }

    /**
     * Calcula a exponenciação modular {@code this^expoente mod modulo}.
     *
     * @param expoente expoente não negativo
     * @param modulo   módulo estritamente positivo
     * @return resultado de {@code (this^expoente) mod modulo}
     * @throws NullPointerException se {@code expoente} ou {@code modulo} forem {@code null}
     * @throws ArithmeticException  se {@code expoente < 0} ou {@code modulo <= 0}
     */
    public BigInteiro potenciaModular(BigInteiro expoente, BigInteiro modulo) {
        // TODO (Parte 2 - Xaves): reutilizado por Miller-Rabin em isPrime()
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): potenciaModular(BigInteiro, BigInteiro)");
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
     * @return {@code mdc(|this|, |val|)}
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro mdc(BigInteiro val) {
        // TODO (Parte 2 - Xaves): algoritmo de Euclides
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): mdc(BigInteiro)");
    }

    /**
     * Calcula o mínimo múltiplo comum entre {@code this} e {@code val}.
     *
     * @param val segundo operando
     * @return {@code mmc(|this|, |val|)} (ou {@code 0} se algum operando for {@code 0})
     * @throws NullPointerException se {@code val} for {@code null}
     */
    public BigInteiro mmc(BigInteiro val) {
        // TODO (Parte 2 - Xaves): (|this| / mdc(this, val)) * |val|
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): mmc(BigInteiro)");
    }

    /**
     * Calcula o fatorial de {@code n} ({@code n!}).
     *
     * @param n inteiro não negativo
     * @return {@code n!}
     * @throws IllegalArgumentException se {@code n < 0}
     */
    public static BigInteiro fatorial(int n) {
        // TODO (Parte 2 - Xaves)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): fatorial(int)");
    }

    // =========================================================================
    // === Métodos Auxiliares Internos                                       ===
    // =========================================================================

    /**
     * Remove blocos {@code 0} à esquerda (final do array em ordem little-endian),
     * preservando pelo menos um elemento ({@code {0}} para zero).
     *
     * @param blocos array de blocos
     * @return array normalizado sem zeros à esquerda
     */
    private static int[] removerZerosEsquerda(int[] blocos) {
        int ultimo = blocos.length - 1;
        while (ultimo > 0 && blocos[ultimo] == 0) {
            ultimo--;
        }
        if (ultimo == blocos.length - 1) {
            return blocos;
        }
        return Arrays.copyOf(blocos, ultimo + 1);
    }

    /**
     * Compara duas magnitudes positivas/zero em base 10^9 (little-endian).
     *
     * @return negativo se {@code a < b}, {@code 0} se iguais, positivo se {@code a > b}
     */
    private static int compararMagnitude(int[] a, int[] b) {
        if (a.length != b.length) {
            return Integer.compare(a.length, b.length);
        }
        for (int i = a.length - 1; i >= 0; i--) {
            if (a[i] != b[i]) {
                return Integer.compare(a[i], b[i]);
            }
        }
        return 0;
    }

    /**
     * Soma duas magnitudes em base 10^9 (little-endian).
     */
    private static int[] somarMagnitude(int[] a, int[] b) {
        int tamMax = Math.max(a.length, b.length);
        int[] resultado = new int[tamMax + 1];
        long transporte = 0;

        for (int i = 0; i < tamMax; i++) {
            long soma = transporte;
            if (i < a.length) {
                soma += a[i];
            }
            if (i < b.length) {
                soma += b[i];
            }
            if (soma >= BASE) {
                resultado[i] = (int) (soma - BASE);
                transporte = 1;
            } else {
                resultado[i] = (int) soma;
                transporte = 0;
            }
        }

        if (transporte > 0) {
            resultado[tamMax] = (int) transporte;
            return resultado;
        }
        return Arrays.copyOf(resultado, tamMax);
    }

    /**
     * Subtrai duas magnitudes em base 10^9 (little-endian). Pré-condição: {@code a >= b}.
     */
    private static int[] subtrairMagnitude(int[] a, int[] b) {
        int[] resultado = new int[a.length];
        int emprestimo = 0;

        for (int i = 0; i < a.length; i++) {
            int diferenca = a[i] - emprestimo - (i < b.length ? b[i] : 0);
            if (diferenca < 0) {
                diferenca += BASE;
                emprestimo = 1;
            } else {
                emprestimo = 0;
            }
            resultado[i] = diferenca;
        }

        return removerZerosEsquerda(resultado);
    }

    /**
     * Calcula simultaneamente o quociente e o resto de {@code this / val}.
     * Atalho O(n) para divisor de 1 bloco e divisão longa com pesquisa binária no caso geral.
     *
     * @return array {@code {quociente, resto}}
     */
    private BigInteiro[] dividirComResto(BigInteiro val) {
        // TODO (Parte 2 - Xaves)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): dividirComResto");
    }

    /**
     * Multiplica a magnitude deste número por um inteiro no intervalo {@code [0, BASE - 1]}.
     * Útil para a pesquisa binária dentro de {@link #dividirComResto(BigInteiro)}.
     */
    private BigInteiro multiplicarPorInt(int m) {
        // TODO (Parte 2 - Xaves)
        throw new UnsupportedOperationException("Por implementar (Parte 2 - Xaves): multiplicarPorInt");
    }
}
