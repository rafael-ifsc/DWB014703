package br.edu.ifsc.apilivros.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.apilivros.model.Livro;

public interface LivroRepository extends JpaRepository<Livro, Integer> {

    boolean existsByIsbn(String isbn);

    boolean existsByIsbnAndIdNot(String isbn, Integer id);

    boolean existsByAutorId(Integer autorId);

    boolean existsByEditoraId(Integer editoraId);
}
