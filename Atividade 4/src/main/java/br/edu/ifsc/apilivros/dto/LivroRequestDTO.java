package br.edu.ifsc.apilivros.dto;

import java.math.BigDecimal;

import br.edu.ifsc.apilivros.model.StatusLivro;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Dados de entrada do livro. O preco de venda e a data de cadastro
 * nao sao informados: o servico calcula/preenche esses campos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivroRequestDTO {

    @NotBlank(message = "O título é obrigatório.")
    @Size(max = 150, message = "O título deve ter no máximo 150 caracteres.")
    private String titulo;

    @NotBlank(message = "O ISBN é obrigatório.")
    // 10 digitos (o ultimo pode ser X) ou 13 digitos, com hifens opcionais
    @Pattern(regexp = "^(\\d-?){9}[\\dXx]$|^(\\d-?){12}\\d$",
            message = "ISBN inválido (use ISBN-10 ou ISBN-13, ex.: 978-85-359-0277-1).")
    private String isbn;

    @NotNull(message = "O preço de custo é obrigatório.")
    @Positive(message = "O preço de custo deve ser maior que zero.")
    @Digits(integer = 8, fraction = 2, message = "O preço de custo aceita até 2 casas decimais.")
    private BigDecimal precoDeCusto;

    @NotNull(message = "A margem de lucro é obrigatória.")
    @DecimalMin(value = "0.0", message = "A margem de lucro não pode ser negativa.")
    @Digits(integer = 3, fraction = 2, message = "A margem de lucro aceita até 2 casas decimais.")
    private BigDecimal margemDeLucro;

    // opcional: se nao vier, o livro e cadastrado como DISPONIVEL
    private StatusLivro status;

    @NotNull(message = "O id do autor é obrigatório.")
    private Integer autorId;

    @NotNull(message = "O id da editora é obrigatório.")
    private Integer editoraId;
}
