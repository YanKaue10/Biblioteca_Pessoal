const url = "http://localhost:8080/autor"; // sem /autores

async function criarAutor() {
    const autor = {
        nomeAutor: document.getElementById("nomeAutor").value
    };

    await fetch("http://localhost:8080/autor", { // endpoint de POST único
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(autor) // enviar objeto simples
    });

    listarAutores();
}

// 🔥 LISTAR AUTORES (GET)
async function listarAutores() {
    const response = await fetch(url);
    const autores = await response.json();

    const lista = document.getElementById("listaAutores");
    lista.innerHTML = "";

    autores.forEach(autor => {
        const item = document.createElement("li");

        item.innerHTML = `
            ID: ${autor.id} | 
            Nome: ${autor.nomeAutor}
        `;

        lista.appendChild(item);
    });
}

// 🔥 ATUALIZAR AUTOR (PUT)
async function atualizarAutor() {
    const id = document.getElementById("idAutor").value;

    const autor = {
        nomeAutor: document.getElementById("nomeAutor").value
    };

    await fetch(`${url}/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(autor)
    });

    listarAutores();
}

// 🔥 DELETAR AUTOR (DELETE)
async function deletarAutor() {
    const id = document.getElementById("idAutor").value;

    await fetch(`${url}/${id}`, {
        method: "DELETE"
    });

    listarAutores();
}

// 🔥 CARREGAR LISTA AUTOMATICAMENTE
listarAutores();