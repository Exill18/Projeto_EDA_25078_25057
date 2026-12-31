package pt.ipt.eda.biginteiro;

/**
 * Exceção lançada quando uma {@link String} não representa um inteiro válido
 * ou quando um {@link BigInteiro} não pode ser convertido para {@code int} ou {@code long}.
 *
 * <p>É uma exceção não verificada ({@link RuntimeException}) por paralelismo com
 * {@link NumberFormatException} usada em {@link java.math.BigInteger}.</p>
 */
public class InteiroNaoValido extends RuntimeException {

    /**
     * Cria uma exceção sem mensagem detalhada.
     */
    public InteiroNaoValido() {
        super();
    }

    /**
     * Cria uma exceção com uma mensagem descritiva do erro.
     *
     * @param mensagem descrição do erro ocorrido
     */
    public InteiroNaoValido(String mensagem) {
        super(mensagem);
    }

    /**
     * Cria uma exceção com mensagem descritiva e causa original.
     *
     * @param mensagem descrição do erro ocorrido
     * @param causa    exceção que originou este erro
     */
    public InteiroNaoValido(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
