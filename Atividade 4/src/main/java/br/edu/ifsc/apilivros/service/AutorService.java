package br.edu.ifsc.apilivros.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifsc.apilivros.dto.AutorRequestDTO;
import br.edu.ifsc.apilivros.dto.AutorResponseDTO;
import br.edu.ifsc.apilivros.exception.RecursoNaoEncontradoException;
import br.edu.ifsc.apilivros.exception.RegraDeNegocioException;
import br.edu.ifsc.apilivros.model.Autor;
import br.edu.ifsc.apilivros.repository.AutorRepository;
import br.edu.ifsc.apilivros.repository.LivroRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AutorService {

    private final AutorRepository autorRepository;
    private final LivroRepository livroRepository;
    private final ModelMapper mapper;

    @Transactional(readOnly = true)
    public List<AutorResponseDTO> listar() {
        return autorRepository.findAll().stream()
                .map(autor -> mapper.map(autor, AutorResponseDTO.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public AutorResponseDTO buscar(Integer id) {
        return mapper.map(buscarEntidade(id), AutorResponseDTO.class);
    }

    @Transactional
    public AutorResponseDTO criar(AutorRequestDTO dto) {
        Autor autor = mapper.map(dto, Autor.class);
        return mapper.map(autorRepository.save(autor), AutorResponseDTO.class);
    }

    @Transactional
    public AutorResponseDTO atualizar(Integer id, AutorRequestDTO dto) {
        Autor autor = buscarEntidade(id);
        mapper.map(dto, autor);
        return mapper.map(autorRepository.save(autor), AutorResponseDTO.class);
    }

    @Transactional
    public void remover(Integer id) {
        Autor autor = buscarEntidade(id);
        if (livroRepository.existsByAutorId(id)) {
            throw new RegraDeNegocioException("O autor possui livros cadastrados e não pode ser removido.");
        }
        autorRepository.delete(autor);
    }

    /** Usado tambem pelo LivroService para validar o autor informado. */
    @Transactional(readOnly = true)
    public Autor buscarEntidade(Integer id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Autor", id));
    }
}
