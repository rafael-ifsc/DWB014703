package br.edu.ifsc.apilivros.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.edu.ifsc.apilivros.dto.LivroRequestDTO;
import br.edu.ifsc.apilivros.model.Livro;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();
        // STRICT: so copia atributos com nomes equivalentes
        mapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STRICT);

        // autorId/editoraId viram entidades no LivroService (buscando no banco).
        // Sem este skip, o ModelMapper poderia copiar autorId para autor.id
        // e alterar o id do autor ja cadastrado.
        mapper.typeMap(LivroRequestDTO.class, Livro.class).addMappings(m -> {
            m.skip(Livro::setId);
            m.skip(Livro::setAutor);
            m.skip(Livro::setEditora);
            m.skip(Livro::setPrecoDeVenda);
            m.skip(Livro::setDataDeCadastro);
        });
        return mapper;
    }
}
