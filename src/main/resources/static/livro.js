const url = "http://localhost:8080/livro";

// 🔥 CRIAR LIVRO (POST)
async function criarLivro() {
    const livro = {
        nomeLivro: document.getElementById("nomeLivro").value,
        descricao: document.getElementById("descricao").value,
        dataInicio: document.getElementById("dataInicio").value,
        dataFim: document.getElementById("dataFim").value,
        statusLivro: document.getElementById("statusLivro").value,
        autor: {
            id: document.getElementById("idAutor").value
        }
    };

    await fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(livro) // enviar objeto simples
    });
    listarLivros();
}

// 🔥 LISTAR LIVROS (GET)
async function listarLivros() {
    const response = await fetch(url);
    const livros = await response.json();

    const lista = document.getElementById("listaLivros");
    lista.innerHTML = "";

    livros.forEach(livro => {
        const item = document.createElement("li");

        item.innerHTML = `
            ID: ${livro.id} | 
            Nome: ${livro.nomeLivro} | 
            Status: ${livro.statusLivro} | 
            Autor ID: ${livro.autor?.id}
        `;

        lista.appendChild(item);
    });
}

// 🔥 ATUALIZAR LIVRO (PUT)
async function atualizarLivro() {
    const id = document.getElementById("idLivro").value;

    const livro = {
        nomeLivro: document.getElementById("nomeLivro").value,
        descricao: document.getElementById("descricao").value,
        dataInicio: document.getElementById("dataInicio").value,
        dataFim: document.getElementById("dataFim").value,
        statusLivro: document.getElementById("statusLivro").value,
        autor: {
            id: document.getElementById("idAutor").value
        }
    };

    await fetch(`${url}/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(livro)
    });

    listarLivros();
}

// 🔥 DELETAR LIVRO (DELETE)
async function deletarLivro() {
    const id = document.getElementById("idLivro").value;

    await fetch(`${url}/${id}`, {
        method: "DELETE"
    });

    listarLivros();
}

// 🔥 CARREGAR LISTA AUTOMATICAMENTE
listarLivros();