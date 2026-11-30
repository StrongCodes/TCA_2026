 // LÓGICA DAS ABAS DA MINHA GARAGEM

let AbaGaragemAtual = "compras";


// AO ABRIR A TELA, CARREGA OS DADOS

document.addEventListener("DOMContentLoaded", function () {

    CarregarNomeClienteGaragem();
    CarregarComprasGaragem();
    CarregarLocacoesGaragem();

});


// SELECIONAR ABA

function SelecionarAbaGaragem(aba) {

    AbaGaragemAtual = aba;

    const DivCompras = document.getElementById(
        "DivComprasGaragem"
    );

    const DivLocacoes = document.getElementById(
        "DivLocacoesGaragem"
    );

    const BotaoCompras = document.getElementById(
        "BotaoAbaCompras"
    );

    const BotaoLocacoes = document.getElementById(
        "BotaoAbaLocacoes"
    );


    if (AbaGaragemAtual === "compras") {

        DivCompras.style.display = "flex";
        DivLocacoes.style.display = "none";

        BotaoCompras.classList.add("Selecionada");
        BotaoLocacoes.classList.remove("Selecionada");

    }

    else if (AbaGaragemAtual === "locacoes") {

        DivCompras.style.display = "none";
        DivLocacoes.style.display = "flex";

        BotaoCompras.classList.remove("Selecionada");
        BotaoLocacoes.classList.add("Selecionada");

    }

}


// CARREGAR NOME DO CLIENTE

async function CarregarNomeClienteGaragem() {

    try {

        const resposta = await fetch(
            "/api/VerificaSessao"
        );

        if (!resposta.ok) {
            throw new Error("ERRO_AO_VERIFICAR_SESSAO");
        }

        const dados = await resposta.json();

        if (!dados.logado) {

            window.location.href = "/TELAS/TelaPrincipal.html";
            return;

        }

        document.getElementById(
            "ParagrafoNomeClienteGaragem"
        ).textContent = dados.nome;

    }

    catch (erro) {

        console.error(
            "Erro ao carregar o cliente:",
            erro
        );

        document.getElementById(
            "ParagrafoNomeClienteGaragem"
        ).textContent = "Cliente";

    }

}


// CARREGAR COMPRAS

async function CarregarComprasGaragem() {

    const DivLista = document.getElementById(
        "DivListaComprasGaragem"
    );

    try {

        const resposta = await fetch(
            "/api/MinhasCompras"
        );

        if (!resposta.ok) {
            throw new Error("ERRO_AO_CONSULTAR_COMPRAS");
        }

        const compras = await resposta.json();

        if (compras.length === 0) {

            MostrarMensagemGaragem(
                DivLista,
                "Nenhuma compra encontrada.",
                "Quando você adquirir um veículo, ele aparecerá aqui.",
                "car-front"
            );

            return;

        }

        DivLista.innerHTML = "";

        compras.forEach(compra => {

            DivLista.innerHTML += CriarCartaoCompra(compra);

        });

    }

    catch (erro) {

        console.error(
            "Erro ao carregar compras:",
            erro
        );

        MostrarMensagemGaragem(
            DivLista,
            "Não foi possível carregar suas compras.",
            "Tente atualizar a página.",
            "alert-circle"
        );

    }

}


// CARREGAR LOCAÇÕES

async function CarregarLocacoesGaragem() {

    const DivLista = document.getElementById(
        "DivListaLocacoesGaragem"
    );

    try {

        const resposta = await fetch(
            "/api/MinhasLocacoes"
        );

        if (!resposta.ok) {
            throw new Error("ERRO_AO_CONSULTAR_LOCACOES");
        }

        const locacoes = await resposta.json();

        if (locacoes.length === 0) {

            MostrarMensagemGaragem(
                DivLista,
                "Nenhuma locação encontrada.",
                "Quando você alugar um veículo, ele aparecerá aqui.",
                "key-round"
            );

            return;

        }

        DivLista.innerHTML = "";

        locacoes.forEach(locacao => {

            DivLista.innerHTML += CriarCartaoLocacao(locacao);

        });

    }

    catch (erro) {

        console.error(
            "Erro ao carregar locações:",
            erro
        );

        MostrarMensagemGaragem(
            DivLista,
            "Não foi possível carregar suas locações.",
            "Tente atualizar a página.",
            "alert-circle"
        );

    }

}


// CRIAR CARTÃO DE COMPRA

function CriarCartaoCompra(compra) {

    const imagem = ObterCaminhoImagemGaragem(
        compra.modelo
    );

    return `

        <div class="CartaoVeiculoGaragem">

            <div class="DivImagemVeiculoGaragem">

                <img
                    src="${imagem}"
                    alt="${EscaparHTML(compra.modelo)}"
                    onerror="this.style.display='none'"
                >

            </div>

            <div class="DivInformacoesVeiculoGaragem">

                <span class="EtiquetaTipoGaragem">
                    VEÍCULO COMPRADO
                </span>

                <h3>
                    ${EscaparHTML(compra.modelo)}
                </h3>

                <p>
                    Ano: ${EscaparHTML(compra.ano)}
                </p>

                <p>
                    Cor: ${EscaparHTML(compra.cor)}
                </p>

                <p>
                    Compra realizada em:
                    ${FormatarDataGaragem(compra.dataCompra)}
                </p>

                <p>
                    Quantidade de parcelas:
                    ${EscaparHTML(compra.quantidadeParcelas)}
                </p>

                <div class="DivValorVeiculoGaragem">

                    <span>Valor total</span>

                    <strong>
                        ${FormatarMoedaGaragem(compra.valorTotal)}
                    </strong>

                </div>

            </div>

        </div>

    `;

}


// CRIAR CARTÃO DE LOCAÇÃO

function CriarCartaoLocacao(locacao) {

    const imagem = ObterCaminhoImagemGaragem(
        locacao.modelo
    );

    return `

        <div class="CartaoVeiculoGaragem">

            <div class="DivImagemVeiculoGaragem">

                <img
                    src="${imagem}"
                    alt="${EscaparHTML(locacao.modelo)}"
                    onerror="this.style.display='none'"
                >

            </div>

            <div class="DivInformacoesVeiculoGaragem">

                <span class="EtiquetaTipoGaragem Locacao">
                    VEÍCULO ALUGADO
                </span>

                <h3>
                    ${EscaparHTML(locacao.modelo)}
                </h3>

                <p>
                    Ano: ${EscaparHTML(locacao.ano)}
                </p>

                <p>
                    Cor: ${EscaparHTML(locacao.cor)}
                </p>

                <p>
                    Locação realizada em:
                    ${FormatarDataGaragem(locacao.dataLocacao)}
                </p>

                <p>
                    Período:
                    ${EscaparHTML(locacao.periodo)} meses
                </p>

                <p>
                    Quantidade de parcelas:
                    ${EscaparHTML(locacao.quantidadeParcelas)}
                </p>

                <div class="DivValorVeiculoGaragem">

                    <span>Valor total</span>

                    <strong>
                        ${FormatarMoedaGaragem(locacao.valorTotal)}
                    </strong>

                </div>

            </div>

        </div>

    `;

}


// CAMINHO DA IMAGEM DO VEÍCULO

function ObterCaminhoImagemGaragem(modelo) {

    const modeloSeguro = encodeURIComponent(modelo);

    return `/imagens/${modeloSeguro}/${modeloSeguro}.png`;

}


// FORMATAR VALORES EM REAIS

function FormatarMoedaGaragem(valor) {

    return Number(valor).toLocaleString(
        "pt-BR",
        {
            style: "currency",
            currency: "BRL"
        }
    );

}


// FORMATAR DATA

function FormatarDataGaragem(data) {

    if (!data) {
        return "Não informada";
    }

    const partes = String(data).split("-");

    if (partes.length !== 3) {
        return data;
    }

    return `${partes[2]}/${partes[1]}/${partes[0]}`;

}


// ESCAPAR TEXTO RECEBIDO DO BANCO

function EscaparHTML(valor) {

    return String(valor ?? "").replace(
        /[&<>"']/g,
        caractere => ({
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;"
        })[caractere]
    );

}


// MOSTRAR MENSAGEM NA LISTA

function MostrarMensagemGaragem(
    elemento,
    titulo,
    descricao,
    icone
) {

    elemento.innerHTML = `

        <div class="DivMensagemGaragem">

            <i data-lucide="${icone}"></i>

            <p>${EscaparHTML(titulo)}</p>

            <span>${EscaparHTML(descricao)}</span>

        </div>

    `;

    if (window.lucide) {
        lucide.createIcons();
    }

}


// BOTÃO VOLTAR

// BOTÃO VOLTAR PARA A TELA PRINCIPAL

function VoltarTelaAnterior() {

    window.location.href = "/index.html";

}