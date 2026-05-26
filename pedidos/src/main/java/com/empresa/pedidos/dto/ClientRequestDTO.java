package com.empresa.pedidos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ClientRequestDTO(
        @NotBlank(message = "o nome não pode estar vazio")
        @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres")
        String name,
        @Pattern(regexp = "\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}", message = "CPF deve estar no formato 000.000.000-00")
        String cpf,
        @Email(message = "O email deve ser válido")
        String email,
        @NotBlank(message = "O telefone é obrigatório")
        String telefone
) {}
