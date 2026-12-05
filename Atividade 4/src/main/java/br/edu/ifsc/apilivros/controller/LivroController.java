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

import br.edu.ifsc.apilivros.dto.LivroRequestDTO;
import br.edu.ifsc.apilivros.dto.LivroResponseDTO;
import br.edu.ifsc.apilivros.service.LivroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/livros")
@RequiredArgsConstructor
@Tag(name = "Livros", description = "CRUD de livros")
public class LivroController {

    private final LivroService service;

    @PostMapping
    @Operation(summary = "Criar um novo livro (preço de venda calculado pela margem)")
    @ApiResponse(responseCode = "201", description = "Livro criado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Autor ou editora não encontrado")
    @ApiResponse(responseCode = "409", description = "ISBN já cadastrado")
    public ResponseEntity<LivroResponseDTO> criar(@Valid @RequestBody LivroRequestDTO dto) {
        LivroResponseDTO criado = service.criar(dto);
        URI local = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(criado.getId()).toUri();
        return ResponseEntity.created(local).body(criado); // 201 + cabecalho Location
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar um livro por ID")
    @ApiResponse(responseCode = "200", description = "Livro encontrado")
    @ApiResponse(responseCode = "404", description = "Livro, autor ou editora não encontrado")
    public ResponseEntity<LivroResponseDTO> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @GetMapping
    @Operation(summary = "Listar todos os livros")
    @ApiResponse(responseCode = "200", description = "Lista retornada (pode ser vazia)")
    public ResponseEntity<List<LivroResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar um livro existente")
    @ApiResponse(responseCode = "200", description = "Livro atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos")
    @ApiResponse(responseCode = "404", description = "Livro, autor ou editora não encontrado")
    @ApiResponse(responseCode = "409", description = "ISBN já cadastrado em outro livro")
    public ResponseEntity<LivroResponseDTO> atualizar(@PathVariable Integer id, @Valid @RequestBody LivroRequestDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover um livro por ID")
    @ApiResponse(responseCode = "204", description = "Livro removido")
    @ApiResponse(responseCode = "404", description = "Livro, autor ou editora não encontrado")
    public ResponseEntity<Void> remover(@PathVariable Integer id) {
        service.remover(id);
        return ResponseEntity.noContent().build(); // 204, sem corpo
    }
}
