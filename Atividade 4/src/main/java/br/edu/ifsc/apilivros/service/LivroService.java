package br.edu.ifsc.apilivros.service;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifsc.apilivros.dto.LivroRequestDTO;
import br.edu.ifsc.apilivros.dto.LivroResponseDTO;
import br.edu.ifsc.apilivros.exception.RecursoNaoEncontradoException;
import br.edu.ifsc.apilivros.exception.RegraDeNegocioException;
import br.edu.ifsc.apilivros.model.Livro;
import br.edu.ifsc.apilivros.model.StatusLivro;
import br.edu.ifsc.apilivros.repository.LivroRepository;
import lombok.RequiredArgsConstructor;

/**
 * Servico de dominio do livro: concentra as regras de negocio
 * (ISBN unico, calculo do preco de venda, data de cadastro e status padrao).
 */
@Service
@RequiredArgsConstructor
public class LivroService {

    private final LivroRepository livroRepository;
    private final AutorService autorService;
    private final EditoraService editoraService;
    private final ModelMapper mapper;

    @Transactional(readOnly = true)
    public List<LivroResponseDTO> listar() {
        return livroRepository.findAll().stream()
                .map(livro -> mapper.map(livro, LivroResponseDTO.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public LivroResponseDTO buscar(Integer id) {
        return mapper.map(buscarEntidade(id), LivroResponseDTO.class);
    }

    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO dto) {
        String isbn = normalizarIsbn(dto.getIsbn());
        if (livroRepository.existsByIsbn(isbn)) {
            throw new RegraDeNegocioException("Já existe um livro cadastrado com o ISBN " + isbn + ".");
        }
        Livro livro = new Livro();
        preencher(livro, dto, isbn);
        livro.setDataDeCadastro(LocalDate.now());
        if (livro.getStatus() == null) {
            livro.setStatus(StatusLivro.DISPONIVEL);
        }
        return mapper.map(livroRepository.save(livro), LivroResponseDTO.class);
    }

    @Transactional
    public LivroResponseDTO atualizar(Integer id, LivroRequestDTO dto) {
        Livro livro = buscarEntidade(id);
        String isbn = normalizarIsbn(dto.getIsbn());
        if (livroRepository.existsByIsbnAndIdNot(isbn, id)) {
            throw new RegraDeNegocioException("Já existe outro livro cadastrado com o ISBN " + isbn + ".");
        }
        StatusLivro statusAtual = livro.getStatus();
        preencher(livro, dto, isbn);
        if (livro.getStatus() == null) {
            livro.setStatus(statusAtual); // PUT sem status mantem o status anterior
        }
        return mapper.map(livroRepository.save(livro), LivroResponseDTO.class);
    }

    @Transactional
    public void remover(Integer id) {
        livroRepository.delete(buscarEntidade(id));
    }

    private Livro buscarEntidade(Integer id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro", id));
    }

    private void preencher(Livro livro, LivroRequestDTO dto, String isbn) {
        mapper.map(dto, livro); // titulo, precoDeCusto, margemDeLucro, status
        livro.setIsbn(isbn);
        livro.setAutor(autorService.buscarEntidade(dto.getAutorId()));
        livro.setEditora(editoraService.buscarEntidade(dto.getEditoraId()));
        livro.calcularPrecoVenda();
    }

    // guarda o ISBN so com digitos (e X final), para "978-85-..." e "97885..." serem o mesmo livro
    private String normalizarIsbn(String isbn) {
        return isbn.replace("-", "").trim().toUpperCase();
    }
}
