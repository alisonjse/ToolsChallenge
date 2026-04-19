package br.com.toolschallenge.exception;

public class TransacaoDuplicadaException extends RuntimeException {
    public TransacaoDuplicadaException(String id) {
        super("Já existe um pagamento registrado com o id: " + id);
    }
}

