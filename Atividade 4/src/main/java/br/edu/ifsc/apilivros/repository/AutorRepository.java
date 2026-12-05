package br.edu.ifsc.apilivros.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.apilivros.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Integer> {
}
