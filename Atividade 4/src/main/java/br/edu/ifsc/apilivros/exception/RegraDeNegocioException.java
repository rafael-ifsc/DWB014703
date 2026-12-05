package br.edu.ifsc.apilivros.exception;

/** Lancada quando a operacao viola uma regra do sistema (ex.: ISBN repetido). Vira HTTP 409. */
public class RegraDeNegocioException extends RuntimeException {

    public RegraDeNegocioException(String mensagem) {
        super(mensagem);
    }
}
