package br.edu.ifsc.apilivros;

import static org.hamcrest.Matchers.hasKey;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class ApiLivrosApplicationTests {

    @Autowired
    private MockMvc mvc;

    private MockHttpServletRequestBuilder auth(MockHttpServletRequestBuilder req) {
        return req.with(httpBasic("admin", "admin123")).contentType(MediaType.APPLICATION_JSON);
    }

    @Test
    void semAutenticacaoRetorna401() throws Exception {
        mvc.perform(get("/livros")).andExpect(status().isUnauthorized());
    }

    @Test
    void crudCompletoComRegrasDeNegocio() throws Exception {
        mvc.perform(auth(post("/autores")).content("""
                {"nome":"Érico Veríssimo","email":"erico@exemplo.com","nacionalidade":"Brasileira"}"""))
            .andExpect(status().isCreated())
            .andExpect(header().string("Location", org.hamcrest.Matchers.endsWith("/autores/1")));

        mvc.perform(auth(post("/editoras")).content("""
                {"nome":"Companhia das Letras","email":"contato@cia.com","cidade":"São Paulo","estado":"sp"}"""))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.estado").value("SP"));

        // preco de venda = 50,00 + 40% = 70,00
        mvc.perform(auth(post("/livros")).content("""
                {"titulo":"O Tempo e o Vento","isbn":"978-85-359-0277-1","precoDeCusto":50.00,
                 "margemDeLucro":40,"autorId":1,"editoraId":1}"""))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.precoDeVenda").value(70.00))
            .andExpect(jsonPath("$.status").value("DISPONIVEL"))
            .andExpect(jsonPath("$.isbn").value("9788535902771"))
            .andExpect(jsonPath("$.autor.nome").value("Érico Veríssimo"));

        // ISBN repetido -> 409
        mvc.perform(auth(post("/livros")).content("""
                {"titulo":"Copia","isbn":"9788535902771","precoDeCusto":10,"margemDeLucro":10,"autorId":1,"editoraId":1}"""))
            .andExpect(status().isConflict());

        // validacao -> 400 com os campos
        mvc.perform(auth(post("/livros")).content("""
                {"titulo":"","isbn":"123","precoDeCusto":-5,"margemDeLucro":10,"autorId":1}"""))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.campos", hasKey("titulo")))
            .andExpect(jsonPath("$.campos", hasKey("isbn")))
            .andExpect(jsonPath("$.campos", hasKey("precoDeCusto")))
            .andExpect(jsonPath("$.campos", hasKey("editoraId")));

        // autor inexistente -> 404
        mvc.perform(auth(post("/livros")).content("""
                {"titulo":"X","isbn":"8535902775","precoDeCusto":10,"margemDeLucro":10,"autorId":99,"editoraId":1}"""))
            .andExpect(status().isNotFound());

        // segundo autor para testar a troca de autor no PUT
        mvc.perform(auth(post("/autores")).content("""
                {"nome":"Lya Luft","email":"lya@exemplo.com","nacionalidade":"Brasileira"}"""))
            .andExpect(status().isCreated());

        mvc.perform(auth(put("/livros/1")).content("""
                {"titulo":"O Tempo e o Vento - vol. 1","isbn":"9788535902771","precoDeCusto":60,
                 "margemDeLucro":50,"status":"ESGOTADO","autorId":2,"editoraId":1}"""))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.precoDeVenda").value(90.00))
            .andExpect(jsonPath("$.status").value("ESGOTADO"))
            .andExpect(jsonPath("$.autor.id").value(2));

        // ids dos autores nao foram alterados pelo mapeamento
        mvc.perform(auth(get("/autores/1"))).andExpect(jsonPath("$.nome").value("Érico Veríssimo"));
        mvc.perform(auth(get("/autores/2"))).andExpect(jsonPath("$.nome").value("Lya Luft"));

        // autor com livro nao pode ser removido -> 409
        mvc.perform(auth(delete("/autores/2"))).andExpect(status().isConflict());

        mvc.perform(auth(get("/livros"))).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mvc.perform(auth(delete("/livros/1"))).andExpect(status().isNoContent());
        mvc.perform(auth(get("/livros/1"))).andExpect(status().isNotFound());
        mvc.perform(auth(delete("/autores/2"))).andExpect(status().isNoContent());
        mvc.perform(auth(get("/livros/abc"))).andExpect(status().isBadRequest());
    }
}
