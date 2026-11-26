// CONTROLE DAS JANELAS
let ModoJanela = null;
let OverflowAnterior = "auto";
let TemporizadorPesquisa = null;
let RequisicaoPesquisa = null;








// ABRIR PESQUISA

function AbrirPesquisa() {

    if (ModoJanela === "pesquisa") {
        FecharPesquisa();
        return;
    }

    // Não abre a pesquisa se o login estiver aberto
    if (ModoJanela !== null) return;

    const Fundo = document.getElementById("DivFundo");
    const Janela = document.getElementById("DivJanelaPesquisa");
    const Input = document.getElementById("InputPesquisaCarro");

    if (!Fundo || !Janela || !Input) return;

    OverflowAnterior = document.body.style.overflowY || "auto";

    ModoJanela = "pesquisa";

    Fundo.style.display = "flex";
    Fundo.style.backdropFilter = "blur(5px)";

    Janela.style.display = "flex";

    document.body.style.overflow = "hidden";
    document.body.classList.add("PesquisaAberta");

    Input.value = "";

    document.getElementById("DivResultadosPesquisa").innerHTML = `
        <p class="MensagemPesquisa">
            Digite o modelo do veículo para pesquisar.
        </p>
    `;

    Input.focus();
}








// FECHAR PESQUISA

function FecharPesquisa() {

    if (ModoJanela !== "pesquisa") return;

    clearTimeout(TemporizadorPesquisa);

    if (RequisicaoPesquisa) {
        RequisicaoPesquisa.abort();
        RequisicaoPesquisa = null;
    }

    document.getElementById("DivFundo").style.display = "none";

    document.getElementById("DivFundo").style.backdropFilter = "none";

    document.getElementById("DivJanelaPesquisa").style.display = "none";

    document.body.style.overflowY = OverflowAnterior;
    document.body.style.overflowX = "hidden";

    document.body.classList.remove("PesquisaAberta");

    ModoJanela = null;
}








// CLIQUE NO FUNDO

function CliqueFundo() {

    if (ModoJanela === "pesquisa") {
        FecharPesquisa();
    }
}








// PESQUISA DINÂMICA
async function PesquisarCarrosNaAPI(Pesquisa) {

    const Resultados = document.getElementById("DivResultadosPesquisa");

    if (!Resultados) return;

    Pesquisa = Pesquisa.trim();

    // EVITA PESQUISAR QUANDO O CAMPO ESTIVER VAZIO
    if (!Pesquisa) {

        Resultados.innerHTML = `
            <p class="MensagemPesquisa">
                Digite o modelo do veículo para pesquisar.
            </p>
        `;

        if (RequisicaoPesquisa) {
            RequisicaoPesquisa.abort();
            RequisicaoPesquisa = null;
        }

        return;
    }

    // CANCELA UMA CONSULTA ANTERIOR
    if (RequisicaoPesquisa) {
        RequisicaoPesquisa.abort();
    }

    RequisicaoPesquisa = new AbortController();

    const Sinal = RequisicaoPesquisa.signal;

    Resultados.innerHTML = `
        <p class="MensagemPesquisa">
            Pesquisando veículos...
        </p>
    `;

    try {

        const Resposta = await fetch(
            `/api/PesquisarCarros?termo=${encodeURIComponent(Pesquisa)}`,
            {
                method: "GET",
                signal: Sinal
            }
        );

        if (!Resposta.ok) {
            throw new Error("Erro ao consultar os veículos.");
        }

        const Carros = await Resposta.json();

        // VERIFICA SE A JANELA CONTINUA ABERTA
        if (ModoJanela !== "pesquisa") return;

        // VERIFICA SE EXISTEM RESULTADOS
        if (Carros.length === 0) {

            Resultados.innerHTML = `
                <p class="MensagemPesquisa">
                    Nenhum veículo encontrado.
                </p>
            `;

            return;
        }

        Resultados.innerHTML = "";

        // CRIA UM ELEMENTO PARA CADA CARRO ENCONTRADO
        Carros.forEach(Carro => {

            const Item = document.createElement("div");
            Item.className = "ItemResultadoPesquisa";

            const Imagem = document.createElement("div");
            Imagem.className = "ImagemResultadoPesquisa";

            const Modelo = Carro.modelo;

            const CaminhoImagem =
                `/imagens/${encodeURIComponent(Modelo)}/${encodeURIComponent(Modelo)}.png`;

            Imagem.style.backgroundImage =
                `url('${CaminhoImagem}')`;

            const Informacoes = document.createElement("div");
            Informacoes.className = "InformacoesResultadoPesquisa";

            const TextoModelo = document.createElement("p");
            TextoModelo.className = "ModeloResultadoPesquisa";
            TextoModelo.textContent = Modelo;

            const TextoAno = document.createElement("p");
            TextoAno.className = "AnoResultadoPesquisa";

            TextoAno.textContent =
                Carro.ano !== null && Carro.ano !== undefined
                    ? Carro.ano
                    : "Ano não informado";

            Informacoes.appendChild(TextoModelo);
            Informacoes.appendChild(TextoAno);

            Item.appendChild(Imagem);
            Item.appendChild(Informacoes);

            // ABRE OS DETALHES DO VEÍCULO
            Item.addEventListener("click", () => {

                const ID = Carro.id;

                FecharPesquisa();

                MudaTela("TelaDetalheCarro", ID);

            });

            Resultados.appendChild(Item);

        });

    } catch (Erro) {

        if (Erro.name === "AbortError") return;

        console.error("Erro na pesquisa:", Erro);

        Resultados.innerHTML = `
            <p class="MensagemPesquisa">
                Não foi possível carregar os veículos.
            </p>
        `;

    } finally {

        if (RequisicaoPesquisa.signal === Sinal) {
            RequisicaoPesquisa = null;
        }
    }
}








// DETECTAR DIGITAÇÃO NO CAMPO

document.addEventListener("DOMContentLoaded", () => {

    const Input = document.getElementById("InputPesquisaCarro");

    if (!Input) return;

    Input.addEventListener("input", () => {

        clearTimeout(TemporizadorPesquisa);

        const Pesquisa = Input.value;

        // Pequeno intervalo para evitar consultas excessivas
        TemporizadorPesquisa = setTimeout(() => {

            PesquisarCarrosNaAPI(Pesquisa);

        }, 250);

    });

});