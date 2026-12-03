const formulario = document.getElementById("formAparelho");
const mensagem = document.getElementById("mensagem");

formulario.addEventListener("submit", async function(evento) {

    evento.preventDefault();

    const aparelho = {
        nome: document.getElementById("nome").value,
        marca: document.getElementById("marca").value,
        modelo: document.getElementById("modelo").value,
        lancamento: document.getElementById("lancamento").value,
        tipoAparelho: document.getElementById("tipoAparelho").value
    };

    const csrfToken = document
        .querySelector('meta[name="_csrf"]').content;

    const csrfHeader = document
        .querySelector('meta[name="_csrf_header"]').content;

    try {

        const resposta = await fetch("/api/aparelhos", {

            method: "POST",

            headers: {
                "Content-Type": "application/json",
                [csrfHeader]: csrfToken
            },

            body: JSON.stringify(aparelho)

        });

        if (resposta.ok) {

            mensagem.textContent = "Aparelho cadastrado com sucesso!";
            mensagem.style.color = "green";

            formulario.reset();

        } else {

            mensagem.textContent = "Erro ao cadastrar aparelho.";
            mensagem.style.color = "red";

        }

    } catch (erro) {

        mensagem.textContent = "Erro de conexão com o servidor.";
        mensagem.style.color = "red";

        console.error(erro);

    }

});