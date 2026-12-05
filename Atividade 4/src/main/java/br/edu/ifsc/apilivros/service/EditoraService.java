package br.edu.ifsc.apilivros.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifsc.apilivros.dto.EditoraRequestDTO;
import br.edu.ifsc.apilivros.dto.EditoraResponseDTO;
import br.edu.ifsc.apilivros.exception.RecursoNaoEncontradoException;
import br.edu.ifsc.apilivros.exception.RegraDeNegocioException;
import br.edu.ifsc.apilivros.model.Editora;
import br.edu.ifsc.apilivros.repository.EditoraRepository;
import br.edu.ifsc.apilivros.repository.LivroRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EditoraService {

    private final EditoraRepository editoraRepository;
    private final LivroRepository livroRepository;
    private final ModelMapper mapper;

    @Transactional(readOnly = true)
    public List<EditoraResponseDTO> listar() {
        return editoraRepository.findAll().stream()
                .map(editora -> mapper.map(editora, EditoraResponseDTO.class))
                .toList();
    }

    @Transactional(readOnly = true)
    public EditoraResponseDTO buscar(Integer id) {
        return mapper.map(buscarEntidade(id), EditoraResponseDTO.class);
    }

    @Transactional
    public EditoraResponseDTO criar(EditoraRequestDTO dto) {
        Editora editora = mapper.map(dto, Editora.class);
        padronizarEstado(editora);
        return mapper.map(editoraRepository.save(editora), EditoraResponseDTO.class);
    }

    @Transactional
    public EditoraResponseDTO atualizar(Integer id, EditoraRequestDTO dto) {
        Editora editora = buscarEntidade(id);
        mapper.map(dto, editora);
        padronizarEstado(editora);
        return mapper.map(editoraRepository.save(editora), EditoraResponseDTO.class);
    }

    @Transactional
    public void remover(Integer id) {
        Editora editora = buscarEntidade(id);
        if (livroRepository.existsByEditoraId(id)) {
            throw new RegraDeNegocioException("A editora possui livros cadastrados e não pode ser removida.");
        }
        editoraRepository.delete(editora);
    }

    @Transactional(readOnly = true)
    public Editora buscarEntidade(Integer id) {
        return editoraRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Editora", id));
    }

    // grava a UF sempre em maiusculas (sc -> SC)
    private void padronizarEstado(Editora editora) {
        if (editora.getEstado() != null) {
            editora.setEstado(editora.getEstado().toUpperCase());
        }
    }
}
