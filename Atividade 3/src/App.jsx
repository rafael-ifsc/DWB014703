import { useState, useEffect } from 'react';
import axios from 'axios';
import './App.css';

// endereço do backend criado com o json-server (npm run api)
const API = 'http://localhost:3001/livros';

export default function App() {
  const [livros, setLivros] = useState([]);
  const [carregando, setCarregando] = useState(true);
  const [erro, setErro] = useState('');

  // o array de dependências vazio [] faz o efeito rodar só no primeiro acesso
  useEffect(() => {
    axios.get(API)
      .then((resposta) => setLivros(resposta.data))
      .catch((falha) => {
        console.error('Erro ao buscar os livros:', falha);
        setErro('Não foi possível carregar os livros. O json-server está rodando na porta 3001?');
      })
      .finally(() => setCarregando(false));
  }, []);

  return (
    <div className="container-pagina">
      <header className="topo">
        <h1>Lista de Livros</h1>
      </header>

      <main className="caixa">
        {carregando && <p className="aviso">Carregando livros...</p>}
        {erro && <p className="aviso erro">{erro}</p>}

        {!carregando && !erro && (
          <ul className="lista-livros">
            {livros.map((livro) => (
              <li key={livro.id}>
                <span className="titulo">{livro.titulo}</span>
                <span className="detalhe">{livro.autor} ({livro.ano})</span>
              </li>
            ))}
          </ul>
        )}
      </main>
    </div>
  );
}
