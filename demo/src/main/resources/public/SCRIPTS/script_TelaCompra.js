// LÓGICA DE PEROSNALIZAR A TELA DE COMPRA:

let PrecoCompra = 0;
let PagamentoCompra = null;

window.addEventListener("DOMContentLoaded", async () => {
    const id = sessionStorage.getItem("IDdetalhes");

    if (id === null) {
        console.error("ID do carro não encontrado.");
        return;
    }

    await PersonalizaTelaCompra(id);
});


async function PersonalizaTelaCompra(id) {
    try {
        const modelo = await ConsultarCarroPorID(
            id,
            "modelo_carro"
        );

        const cor = await ConsultarCarroDisponivelPorID(
            id,
            "cor_carroDisponivel"
        );

        // PREÇO ORIGINAL
        const precoOriginal = Number(
            await ConsultarCarroDisponivelPorID(
                id,
                "preco_carroDisponivel"
            )
        );

        const ParagrafoPreco = document.getElementById(
            "ParagrafoPrecoCompra"
        );

        // O PREÇO ORIGINAL É O PADRÃO
        PrecoCompra = precoOriginal;

        ParagrafoPreco.innerText =
            `R$ ${FormataMoeda(precoOriginal)}`;

        // CONSULTA OPCIONAL DO DESCONTO
        try {
            const IDDesconto = await ConsultarCarroDisponivelPorID(
                id,
                "desconto_id_desconto_pk"
            );

            if (
                IDDesconto !== "null" &&
                IDDesconto !== null &&
                IDDesconto !== "" &&
                Number(IDDesconto) > 0
            ) {
                const porcentagem = Number(
                    await ConsultarDescontoPorID(
                        IDDesconto,
                        "porcentagem_desconto"
                    )
                );

                if (
                    Number.isFinite(porcentagem) &&
                    porcentagem > 0
                ) {
                    PrecoCompra = precoOriginal * (
                        1 - porcentagem / 100
                    );

                    ParagrafoPreco.innerHTML = `
                        <span class="PrecoOriginalCompra">
                            R$ ${FormataMoeda(precoOriginal)}
                        </span>
                        <br>
                        <span class="PrecoDescontoCompra">
                            R$ ${FormataMoeda(PrecoCompra)}
                        </span>
                    `;
                }
            }

        } catch (erroDesconto) {
            // SEM DESCONTO: MANTÉM O PREÇO ORIGINAL
            console.info(
                "Veículo sem desconto. Preço original mantido."
            );
        }

        // IMAGEM
        document.getElementById(
            "DivImagemCompra"
        ).style.backgroundImage =
            `url('/imagens/${modelo}/${modelo}.png')`;

        // MODELO
        document.getElementById(
            "ParagrafoModeloCompra"
        ).innerText = modelo;

        // COR
        document.getElementById(
            "ParagrafoCorCompra"
        ).innerText = cor;

        // ATUALIZA PARCELAMENTO
        AtualizaParcelamento();

    } catch (erro) {
        console.error(
            "Erro ao personalizar tela de compra:",
            erro
        );

        document.getElementById(
            "ParagrafoModeloCompra"
        ).innerText = "Erro ao carregar veículo";
    }
}








// CONSULTAR DESCONTO

async function ConsultarDescontoPorID(
    ID,
    AtributoDesejado
) {

    const resposta = await fetch(
        `/api/ConsultarDescontoPorID/${ID}/${AtributoDesejado}`
    );

    if (!resposta.ok) {
        throw new Error("Erro ao consultar desconto");
    }

    return await resposta.text();
}








// FORMATAR VALORES

function FormataMoeda(valor) {

    return Number(valor).toLocaleString("pt-BR", {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });

}








// SELECIONAR PAGAMENTO

function SelecionaPagamento(pagamento, elemento) {

    PagamentoCompra = pagamento;

    document.querySelectorAll(".DivPagamento").forEach((botao) => {
        botao.classList.remove("DivPagamentoSelecionado");
    });

    elemento.classList.add("DivPagamentoSelecionado");

    document.getElementById(
        "ParagrafoPagamentoSelecionado"
    ).innerText = `Forma selecionada: ${pagamento}`;

}








// ATUALIZAR PARCELAMENTO

function AtualizaParcelamento() {

    const quantidade = Number(
        document.getElementById("SelectParcelasCompra").value
    );

    const valorParcela = PrecoCompra / quantidade;

    document.getElementById(
        "ParagrafoValorParcelaCompra"
    ).innerText =
        `${quantidade}x de R$ ${FormataMoeda(valorParcela)} sem juros`;

}








// FINALIZAR COMPRA

async function FinalizarCompra() {

    const quantidade = Number(
        document.getElementById("SelectParcelasCompra").value
    );

    if (PagamentoCompra === null) {
        alert("Selecione uma forma de pagamento.");
        return;
    }

    if (PrecoCompra <= 0) {
        alert("Não foi possível identificar o valor do veículo.");
        return;
    }

    try {

        // VERIFICA CLIENTE LOGADO
        const respostaSessao = await fetch(
            "/api/VerificaSessao"
        );

        const sessao = await respostaSessao.json();

        if (!sessao.logado) {
            alert("Você precisa estar logado para realizar a compra.");
            return;
        }

        // ID DO CARRO DISPONÍVEL
        const idCarro =
            sessionStorage.getItem("IDdetalhes");

        if (idCarro === null) {
            alert("Não foi possível identificar o veículo.");
            return;
        }

        // ENVIA OS DADOS PARA O JAVA
        const dados = new URLSearchParams();

        dados.append(
            "idCliente",
            sessao.id_cliente
        );

        dados.append(
            "idCarro",
            idCarro
        );

        dados.append(
            "quantidadeParcelas",
            quantidade
        );

        dados.append(
            "metodoPagamento",
            PagamentoCompra
        );

        dados.append(
            "valorTotal",
            PrecoCompra
        );

        const resposta = await fetch(
            "/api/CadastrarCompra",
            {
                method: "POST",
                headers: {
                    "Content-Type":
                        "application/x-www-form-urlencoded"
                },
                body: dados
            }
        );

        if (!resposta.ok) {
            const erro = await resposta.text();
            throw new Error(erro);
        }

        alert(
            `Compra realizada com sucesso!\n\n` +
            `Pagamento: ${PagamentoCompra}\n` +
            `Valor total: R$ ${FormataMoeda(PrecoCompra)}\n` +
            `Parcelamento: ${quantidade}x de R$ ${
                FormataMoeda(
                    PrecoCompra / quantidade
                )
            }`
        );

    } catch (erro) {

        console.error(
            "Erro ao realizar compra:",
            erro
        );

        alert(
            "Não foi possível realizar a compra."
        );
    }
}