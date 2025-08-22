package br.com.meli.dev.challenge.items.shared;

// Exceção de domínio para recursos não encontrados (gera 404)
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
