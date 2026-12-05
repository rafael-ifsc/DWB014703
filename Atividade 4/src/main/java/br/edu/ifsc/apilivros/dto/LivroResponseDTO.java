package br.edu.ifsc.apilivros.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.edu.ifsc.apilivros.model.StatusLivro;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class LivroResponseDTO {
    private Integer id;
    private String titulo;
    private String isbn;
    private BigDecimal precoDeCusto;
    private BigDecimal precoDeVenda;
    private BigDecimal margemDeLucro;
    private LocalDate dataDeCadastro;
    private StatusLivro status;
    private AutorResponseDTO autor;
    private EditoraResponseDTO editora;
}
