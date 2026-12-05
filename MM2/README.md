# Sistema Norteador – Cadastro de Veículos (React)

[![Deploy no Vercel](https://img.shields.io/badge/Vercel-deploy-black?logo=vercel)](https://dwb014703-mm2.vercel.app/)

Mão na Massa 2 – Desenvolvimento Web III.

Formulário em React para cadastrar veículos no Sistema Norteador:

- **useState + onChange**: cada campo é validado enquanto o usuário digita
  (placa no padrão ABC1234 ou Mercosul ABC1D23, marca e modelo com ao menos 2 caracteres).
- **useEffect**: observa os dados e os erros e habilita o botão **Salvar** só quando tudo está válido.
- **POST**: ao salvar, monta e exibe na tela a requisição `POST` completa (método, URL, `Content-Type` e corpo JSON), envia os dados para um endpoint REST (`https://jsonplaceholder.typicode.com/posts`, que simula o backend) e mostra a resposta do servidor.

## 👾 Acesse online

👾 **https://dwb014703-mm2.vercel.app/**

## Para rodar localmente:

```bash
npm install
npm run dev
