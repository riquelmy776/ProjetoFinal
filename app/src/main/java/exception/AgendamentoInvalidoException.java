package exception;

public class AgendamentoInvalidoException extends Exception {
    public AgendamentoInvalidoException(String mensagem) {
        super(mensagem);
    }
}