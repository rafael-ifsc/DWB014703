package br.edu.ifsc.apilivros.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsc.apilivros.model.Editora;

public interface EditoraRepository extends JpaRepository<Editora, Integer> {
}
