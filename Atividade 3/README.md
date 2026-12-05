# Lista de Livros – json-server + React + axios

Atividade Complementar 3 – Desenvolvimento Web III.

- **Backend**: `db.json` servido pelo **json-server** na porta 3001 (rota `/livros`).
- **Frontend**: aplicação React (Vite) que, dentro do `useEffect` com array de
  dependências vazio, faz um `axios.get` para carregar a lista no primeiro acesso.

## Como rodar?

```bash
npm install
npm run api   # terminal 1: sobe o json-server em http://localhost:3001/livros
npm run dev   # terminal 2: abre o React em http://localhost:5173
```
