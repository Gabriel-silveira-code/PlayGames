
const formulario = document.getElementById("formUsuario");
const mensagem = document.getElementById("mensagem");

formulario.addEventListener("submit", async function(event) {

    event.preventDefault();

    const token = document.querySelector(
        'meta[name="_csrf"]'
    ).content;

    const header = document.querySelector(
        'meta[name="_csrf_header"]'
    ).content;

    const dados = {
        nome: document.getElementById("nome").value.trim(),
        email: document.getElementById("email").value.trim(),
        senha: document.getElementById("senha").value.trim(),
        telefone: document.getElementById("telefone").value.trim(),
        endereco: document.getElementById("endereco").value.trim(),
        cpf: document.getElementById("cpf").value.trim(),
        rg: document.getElementById("rg").value.trim()
    };

    try {
        const resposta = await fetch("/api/usuarios", {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                [header]: token
            },
            credentials: "same-origin",
            body: JSON.stringify(dados)
        });

        if (resposta.ok) {
            mensagem.textContent =
                "Usuário cadastrado com sucesso!";

            formulario.reset();
        } else {
            mensagem.textContent =
                "Não foi possível cadastrar o usuário. Código: "
                + resposta.status;
        }

    } catch (erro) {
        console.error(erro);

        mensagem.textContent =
            "Erro de comunicação com o servidor.";
    }

});
