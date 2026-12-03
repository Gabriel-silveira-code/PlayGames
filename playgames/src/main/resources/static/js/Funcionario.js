const lista = document.getElementById("listaAtendimentos");
const mensagem = document.getElementById("mensagem");

const csrfToken = document
    .querySelector('meta[name="_csrf"]').content;

const csrfHeader = document
    .querySelector('meta[name="_csrf_header"]').content;

async function carregarAtendimentos() {

    try {

        const resposta = await fetch(
            "/api/atendimentos/funcionario"
        );

        if (!resposta.ok) {
            throw new Error("Erro HTTP: " + resposta.status);
        }

        const atendimentos = await resposta.json();

        lista.replaceChildren();

        atualizarIndicadores(atendimentos);

        if (atendimentos.length === 0) {
            mensagem.textContent =
                "Nenhum atendimento encontrado.";
            return;
        }

        mensagem.textContent = "";

        atendimentos.forEach(criarCard);

    } catch (erro) {

        mensagem.textContent =
            "Erro ao carregar atendimentos.";

        console.error(erro);
    }
}

function formatarData(data) {

    if (!data) return "Não informado";

    const [ano, mes, dia] = data.split("-");

    return `${dia}/${mes}/${ano}`;
}


function atualizarIndicadores(atendimentos) {

    const comOrdem = atendimentos.filter(
        a => a.aberturaOrdem != null
    ).length;

    document.getElementById("totalAtendimentos")
        .textContent = atendimentos.length;

    document.getElementById("semOrdem")
        .textContent = atendimentos.length - comOrdem;

    document.getElementById("comOrdem")
        .textContent = comOrdem;
}


function adicionarCampo(container, titulo, valor) {

    const p = document.createElement("p");
    const strong = document.createElement("strong");

    strong.textContent = titulo + ": ";

    p.appendChild(strong);
    p.append(valor ?? "Não informado");

    container.appendChild(p);
}


function criarCard(atendimento) {

    const card = document.createElement("article");

    card.className = "card-atendimento";

    const titulo = document.createElement("h3");
    titulo.textContent = atendimento.aparelhoNome;

    card.appendChild(titulo);

    const informacoes = document.createElement("div");
    informacoes.className = "informacoes";

    adicionarCampo(informacoes, "Atendimento",
        atendimento.atendimentoId);

    adicionarCampo(informacoes, "Marca",
        atendimento.aparelhoMarca);

    adicionarCampo(informacoes, "Modelo",
        atendimento.aparelhoModelo);

    adicionarCampo(informacoes, "Tipo",
        atendimento.tipoAparelho);

    adicionarCampo(informacoes, "Recebimento",
        formatarData(atendimento.recebimento));

    adicionarCampo(informacoes, "Serviço solicitado",
        atendimento.servico);

    card.appendChild(informacoes);

   
    const formulario = document.createElement("form");

    formulario.className = "form-diagnostico";

    formulario.innerHTML = `
        <h4>Avaliação do aparelho</h4>

        <label>Condição do aparelho</label>

        <textarea name="condicao"
                  rows="3"
                  required></textarea>

        <h4>Ordem de serviço</h4>

        <label>Diagnóstico técnico</label>

        <textarea name="diagnostico"
                  rows="4"
                  maxlength="2000"
                  required></textarea>

        <label>Status</label>

        <select name="status" required>
            <option value="PENDENTE">
                Pendente
            </option>

            <option value="EM_ANDAMENTO">
                Em andamento
            </option>

            <option value="CONCLUIDO">
                Concluído
            </option>
        </select>

        <button type="submit">
            Salvar diagnóstico
        </button>

        <p class="mensagem-card"
           role="status"></p>
    `;

    
    formulario.elements.condicao.value =
        atendimento.condicao ?? "";

    formulario.elements.diagnostico.value =
        atendimento.diagnostico ?? "";

    formulario.elements.status.value =
        atendimento.status ?? "PENDENTE";

    
    formulario.addEventListener("submit", async evento => {

        evento.preventDefault();

        const dados = {

            condicao:
                formulario.elements.condicao.value.trim(),

            diagnostico:
                formulario.elements.diagnostico.value.trim(),

            status:
                formulario.elements.status.value
        };

        const mensagemCard = formulario.querySelector(
            ".mensagem-card"
        );

        const botao = formulario.querySelector("button");

        botao.disabled = true;

        try {

            await salvarDiagnostico(
                atendimento.atendimentoId,
                dados
            );

            await carregarAtendimentos();

            mensagem.textContent =
                "Diagnóstico atualizado com sucesso!";

        } catch (erro) {

            mensagemCard.textContent =
                "Não foi possível salvar o diagnóstico.";

            mensagemCard.style.color = "#f87171";

            console.error(erro);

        } finally {

            botao.disabled = false;

        }
    });

    card.appendChild(formulario);
    lista.appendChild(card);
}


async function salvarDiagnostico(id, dados) {

    const resposta = await fetch(
        `/api/atendimentos/funcionario/${id}/diagnostico`,
        {
            method: "PATCH",

            headers: {
                "Content-Type": "application/json",
                [csrfHeader]: csrfToken
            },

            body: JSON.stringify(dados)
        }
    );

    if (!resposta.ok || resposta.redirected) {
        throw new Error("Erro HTTP: " + resposta.status);
    }
}


carregarAtendimentos();
