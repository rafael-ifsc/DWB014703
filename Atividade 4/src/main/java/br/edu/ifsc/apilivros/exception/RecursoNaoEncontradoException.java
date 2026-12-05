package br.edu.ifsc.apilivros.exception;

/** Lancada quando um id nao existe no banco. Vira HTTP 404. */
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String recurso, Integer id) {
        super(recurso + " com id " + id + " não encontrado(a).");
    }
}
