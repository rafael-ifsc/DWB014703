package br.edu.ifsc.apilivros.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class EditoraResponseDTO {
    private Integer id;
    private String nome;
    private String email;
    private String cidade;
    private String estado;
}
