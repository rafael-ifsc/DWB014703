package br.edu.ifsc.apilivros.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.edu.ifsc.apilivros.dto.EditoraRequestDTO;
import br.edu.ifsc.apilivros.dto.EditoraResponseDTO;
import br.edu.ifsc.apilivros.service.EditoraService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/editoras")
@RequiredArgsConstructor
@Tag(name = "Editoras", description = "CRUD de editoras")
public class EditoraController {

    private final EditoraService service;

    @PostMapping
    @Operation(summary = "Criar uma nova editora")
    @ApiResponse(responseCode = "201", description = "Editora criada")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    public ResponseEntity<EditoraResponseDTO> criar(@Valid @RequestBody EditoraRequestDTO dto) {
        EditoraResponseDTO criado = service.criar(dto);
        URI local = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(criado.getId()).toUri();
        return ResponseEntity.created(local).body(criado); // 201 + cabecalho Location
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar uma editora por ID")
    @ApiResponse(responseCode = "200", description = "Editora encontrada")
    @ApiResponse(responseCode = "404", description = "Editora não encontrada")
    public ResponseEntity<EditoraResponseDTO> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping
    @Operation(summary = "Listar todas as editoras")
    @ApiResponse(responseCode = "200", description = "Lista retornada (pode ser vazia)")
    public ResponseEntity<List<EditoraResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar uma editora existente")
    @ApiResponse(responseCode = "200", description = "Editora atualizada")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Editora não encontrada")
    public ResponseEntity<EditoraResponseDTO> atualizar(@PathVariable Integer id, @Valid @RequestBody EditoraRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover uma editora por ID")
    @ApiResponse(responseCode = "204", description = "Editora removida")
    @ApiResponse(responseCode = "404", description = "Editora não encontrada")
    @ApiResponse(responseCode = "409", description = "Editora possui livros cadastrados")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        service.remover(id);
        return ResponseEntity.noContent().build(); // 204, sem corpo
    }
}
