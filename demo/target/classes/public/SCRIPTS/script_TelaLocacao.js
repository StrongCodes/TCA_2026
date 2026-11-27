// LÓGICA DE PEROSNALIZAR A TELA DE LOCAÇAO:

let PrecoLocacao = 0;
let PagamentoLocacao = null;

window.addEventListener("DOMContentLoaded", async () => {

    const id = sessionStorage.getItem("IDdetalhes");

    if (id === null) {
        console.error("ID do carro não encontrado.");
        return;
    }

    await PersonalizaTelaLocacao(id);

});







async function PersonalizaTelaLocacao(id) {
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
            "ParagrafoPrecoLocacao"
        );

        // O PREÇO ORIGINAL É O PADRÃO
        PrecoLocacao = precoOriginal;

        ParagrafoPreco.innerText =
            `R$ ${FormataMoedaLocacao(precoOriginal)}`;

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
                    PrecoLocacao = precoOriginal * (
                        1 - porcentagem / 100
                    );

                    ParagrafoPreco.innerHTML = `
                        <span class="PrecoOriginalLocacao">
                            R$ ${FormataMoedaLocacao(precoOriginal)}
                        </span>
                        <br>
                        <span class="PrecoDescontoLocacao">
                            R$ ${FormataMoedaLocacao(PrecoLocacao)}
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
            "DivImagemLocacao"
        ).style.backgroundImage =
            `url('/imagens/${modelo}/${modelo}.png')`;

        // MODELO
        document.getElementById(
            "ParagrafoModeloLocacao"
        ).innerText = modelo;

        // COR
        document.getElementById(
            "ParagrafoCorLocacao"
        ).innerText = cor;

        // ATUALIZA PARCELAMENTO
        AtualizaParcelamentoLocacao();

    } catch (erro) {
        console.error(
            "Erro ao personalizar tela de locação:",
            erro
        );

        document.getElementById(
            "ParagrafoModeloLocacao"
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

function FormataMoedaLocacao(valor) {

    return Number(valor).toLocaleString("pt-BR", {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });

}








// SELECIONAR PAGAMENTO

function SelecionaPagamentoLocacao(pagamento, elemento) {

    PagamentoLocacao = pagamento;

    document.querySelectorAll(".DivPagamentoLocacao").forEach((botao) => {
        botao.classList.remove("DivPagamentoLocacaoSelecionado");
    });

    elemento.classList.add("DivPagamentoLocacaoSelecionado");

    document.getElementById(
        "ParagrafoPagamentoSelecionadoLocacao"
    ).innerText = `Forma selecionada: ${pagamento}`;

}








// ATUALIZAR PARCELAMENTO

function AtualizaParcelamentoLocacao() {

    const quantidade = Number(
        document.getElementById("SelectParcelasLocacao").value
    );

    const valorParcela = PrecoLocacao / quantidade;

    document.getElementById(
        "ParagrafoValorParcelaLocacao"
    ).innerText =
        `${quantidade}x de R$ ${
            FormataMoedaLocacao(valorParcela)
        } sem juros`;

}








// FINALIZAR LOCAÇÃO
function FinalizarLocacao() {

    const quantidade = Number(
        document.getElementById("SelectParcelasLocacao").value
    );

    if (PagamentoLocacao === null) {
        alert("Selecione uma forma de pagamento.");
        return;
    }

    if (PrecoLocacao <= 0) {
        alert("Não foi possível identificar o valor da locação.");
        return;
    }

    alert(
        `Locação selecionada com sucesso!\n\n` +
        `Pagamento: ${PagamentoLocacao}\n` +
        `Valor total: R$ ${FormataMoedaLocacao(PrecoLocacao)}\n` +
        `Parcelamento: ${quantidade}x de R$ ${
            FormataMoedaLocacao(PrecoLocacao / quantidade)
        }`
    );

}