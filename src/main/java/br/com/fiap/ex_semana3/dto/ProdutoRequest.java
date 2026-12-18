package br.com.fiap.ex_semana3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank @Size(max = 100) String nome,
        @NotNull @Positive BigDecimal preco,
        @NotNull @PositiveOrZero Integer quantidadeEmEstoque,
        @Size(max = 30) String cor) {
}