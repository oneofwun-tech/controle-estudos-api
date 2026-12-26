package br.com.thiagolopes.controleestudos.dto;

import java.time.LocalDateTime;
import java.util.List;

// Estrutura padronizada das respostas de erro da API
public record ApiErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        List<String> messages,
        String path) {
}
