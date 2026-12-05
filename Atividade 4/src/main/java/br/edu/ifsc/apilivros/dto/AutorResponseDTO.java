package br.edu.ifsc.apilivros.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AutorResponseDTO {
    private Integer id;
    private String nome;
    private String email;
    private String nacionalidade;
}
