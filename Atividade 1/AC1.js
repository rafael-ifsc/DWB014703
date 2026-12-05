let ajax = new XMLHttpRequest();

ajax.open("GET", "servico.php", true);

ajax.send(null);

ajax.onload = function() {
    if (ajax.status === 200) {
        let elementoDestino = document.getElementById("conteudo");
        if (elementoDestino) {
            elementoDestino.innerHTML = ajax.responseText;
        }
    } else {
        console.error("Erro na comunicação com o servidor. Código de estado: " + ajax.status);
    }
};