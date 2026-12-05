let jsonMatriz = '{"livros": [["O tempo e o Vento", "Érico Veríssimo", 150.00], ["O tigre nas Sombras", "Lya Luft", 20.12], ["Grande Sertão: Veredas", "Guimarães Rosa", 80.00]]}';

let jsonObjetos = '{"livro1": {"titulo": "O tempo e o Vento", "autor": "Érico Veríssimo", "preco": 150.00}, "livro2": {"titulo": "O tigre nas Sombras", "autor": "Lya Luft", "preco": 20.12}, "livro3": {"titulo": "Grande Sertão: Veredas", "autor": "Guimarães Rosa", "preco": 80.00}}';

let objMatriz = JSON.parse(jsonMatriz);
let objObjetos = JSON.parse(jsonObjetos);
let objTabelaMatriz = document.getElementById("tabela-matriz");

let conteudoMatriz = "<table border='1'>";
conteudoMatriz += "<tr><th>Título</th><th>Autor</th><th>Preço (R$)</th></tr>";
for (let i = 0; i < objMatriz.livros.length; i++) {
    conteudoMatriz += "<tr><td>" + objMatriz.livros[i][0] + "</td><td>" + objMatriz.livros[i][1] + "</td><td>" + objMatriz.livros[i][2].toFixed(2) + "</td></tr>";
}
conteudoMatriz += "</table>";
objTabelaMatriz.innerHTML = conteudoMatriz;

let objTabelaObjetos = document.getElementById("tabela-objetos");

let conteudoObjetos = "<table border='1'>";
conteudoObjetos += "<tr><th>Título</th><th>Autor</th><th>Preço (R$)</th></tr>";
for (let chave in objObjetos) {
    conteudoObjetos += "<tr><td>" + objObjetos[chave].titulo + "</td><td>" + objObjetos[chave].autor + "</td><td>" + objObjetos[chave].preco.toFixed(2) + "</td></tr>";
}
conteudoObjetos += "</table>";
objTabelaObjetos.innerHTML = conteudoObjetos;
