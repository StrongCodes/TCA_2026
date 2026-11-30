
let PrecoLocacao = 0;
let PrecoMensalLocacao = 0;
let PagamentoLocacao = null;

const PERCENTUAL_LOCACAO = 3;

// INICIALIZA A TELA
document.addEventListener("DOMContentLoaded", async () => {

    const ID = sessionStorage.getItem("IDdetalhes");

    if (!ID) {
        alert("Não foi possível identificar o veículo.");
        return;
    }

    await PersonalizaTelaLocacao(ID);

});


// CONSULTAR ATRIBUTO DO CARRO
async function ConsultarCarroPorID(ID, AtributoDesejado) {

    const resposta = await fetch(
        `/api/ConsultarCarroPorID/${ID}/${AtributoDesejado}`
    );

    if (!resposta.ok) {
        throw new Error("ERRO_AO_CONSULTAR_CARRO");
    }

    return await resposta.text();
}


// CONSULTAR ATRIBUTO DO CARRO DISPONÍVEL
async function ConsultarCarroDisponivelPorID(ID, AtributoDesejado) {

    const resposta = await fetch(
        `/api/ConsultarCarroDisponivelPorID/${ID}/${AtributoDesejado}`
    );

    if (!resposta.ok) {
        throw new Error("ERRO_AO_CONSULTAR_CARRO_DISPONIVEL");
    }

    return await resposta.text();
}


// PERSONALIZAR TELA
async function PersonalizaTelaLocacao(ID) {

    try {

        const modelo = await ConsultarCarroPorID(
            ID,
            "modelo_carro"
        );

        const cor = await ConsultarCarroDisponivelPorID(
            ID,
            "cor_carroDisponivel"
        );

        const preco = await ConsultarCarroDisponivelPorID(
            ID,
            "preco_carroDisponivel"
        );

        PrecoLocacao = Number(preco);

        if (!Number.isFinite(PrecoLocacao) || PrecoLocacao <= 0) {
            throw new Error("PRECO_DO_VEICULO_INVALIDO");
        }

        // CALCULAR VALOR MENSAL
        PrecoMensalLocacao =
            PrecoLocacao * (PERCENTUAL_LOCACAO / 100);

        // ATUALIZAR IMAGEM
        document.getElementById("DivImagemLocacao").style.backgroundImage =
            `url('/imagens/${modelo}/${modelo}.png')`;

        // ATUALIZAR INFORMAÇÕES
        document.getElementById(
            "ParagrafoModeloLocacao"
        ).textContent = modelo;

        document.getElementById(
            "ParagrafoCorLocacao"
        ).textContent = cor;

        // MOSTRAR PREÇO MENSAL
        document.getElementById(
            "ParagrafoPrecoLocacao"
        ).textContent =
            `${FormataMoedaLocacao(PrecoMensalLocacao)} / mês (${PERCENTUAL_LOCACAO}%)`;

        AtualizaParcelamentoLocacao();

    } catch (erro) {

        console.error("Erro ao carregar veículo:", erro);

        document.getElementById(
            "ParagrafoModeloLocacao"
        ).textContent = "Erro ao carregar veículo.";

        document.getElementById(
            "ParagrafoPrecoLocacao"
        ).textContent = "Preço indisponível.";

    }

}


// FORMATAR MOEDA
function FormataMoedaLocacao(valor) {

    return Number(valor).toLocaleString(
        "pt-BR",
        {
            style: "currency",
            currency: "BRL"
        }
    );

}


// SELECIONAR FORMA DE PAGAMENTO
function SelecionaPagamentoLocacao(pagamento, elemento) {

    PagamentoLocacao = pagamento;

    document.querySelectorAll(
        ".DivPagamentoLocacao"
    ).forEach(opcao => {

        opcao.classList.remove(
            "DivPagamentoLocacaoSelecionado"
        );

    });

    elemento.classList.add(
        "DivPagamentoLocacaoSelecionado"
    );

    document.getElementById(
        "ParagrafoPagamentoSelecionadoLocacao"
    ).textContent =
        `Pagamento selecionado: ${pagamento}`;

}


// ATUALIZAR PAGAMENTOS
function AtualizaParcelamentoLocacao() {

    const periodo = Number(
        document.getElementById(
            "SelectPeriodoLocacao"
        ).value
    );

    const selectParcelas = document.getElementById(
        "SelectParcelasLocacao"
    );

    const paragrafoValor = document.getElementById(
        "ParagrafoValorParcelaLocacao"
    );

    // VERIFICAR PERÍODO
    if (
        !periodo ||
        periodo <= 0 ||
        PrecoMensalLocacao <= 0
    ) {

        paragrafoValor.textContent =
            "Selecione o período da locação";

        return;

    }

    // LIMITAR PAGAMENTOS AO PERÍODO
    Array.from(selectParcelas.options).forEach(opcao => {

        opcao.disabled = Number(opcao.value) > periodo;

    });

    // AJUSTAR QUANTIDADE DE PAGAMENTOS
    if (Number(selectParcelas.value) > periodo) {

        selectParcelas.value = String(periodo);

    }

    const quantidadeParcelas = Number(
        selectParcelas.value
    );

    // CALCULAR VALORES
    const valorTotal =
        PrecoMensalLocacao * periodo;

    const valorParcela =
        valorTotal / quantidadeParcelas;

    // MOSTRAR RESULTADO
    paragrafoValor.textContent =
        `${quantidadeParcelas} pagamento(s) de ${FormataMoedaLocacao(valorParcela)} | Total: ${FormataMoedaLocacao(valorTotal)}`;

}


// FINALIZAR LOCAÇÃO
async function FinalizarLocacao() {

    try {

        const ID = sessionStorage.getItem("IDdetalhes");

        const periodo = Number(
            document.getElementById(
                "SelectPeriodoLocacao"
            ).value
        );

        const quantidadeParcelas = Number(
            document.getElementById(
                "SelectParcelasLocacao"
            ).value
        );

        // VALIDAR DADOS
        if (!ID || Number(ID) <= 0) {

            alert("Veículo inválido.");
            return;

        }

        if (!PagamentoLocacao) {

            alert("Selecione uma forma de pagamento.");
            return;

        }

        if (!periodo || periodo <= 0) {

            alert("Selecione o período da locação.");
            return;

        }

        if (
            quantidadeParcelas <= 0 ||
            quantidadeParcelas > periodo
        ) {

            alert("Quantidade de pagamentos inválida.");
            return;

        }

        if (PrecoLocacao <= 0 || PrecoMensalLocacao <= 0) {

            alert("Não foi possível calcular o preço da locação.");
            return;

        }

        // CALCULAR VALOR TOTAL
        const valorTotal =
            PrecoMensalLocacao * periodo;

        const valorParcela =
            valorTotal / quantidadeParcelas;

        // PREPARAR DADOS
        const dados = new FormData();

        dados.append("idCarro", ID);

        dados.append(
            "quantidadeParcelas",
            quantidadeParcelas
        );

        dados.append(
            "periodoLocacao",
            periodo
        );

        dados.append(
            "metodoPagamento",
            PagamentoLocacao
        );

        dados.append(
            "valorTotal",
            valorTotal.toFixed(2)
        );

        // ENVIAR PARA O JAVA
        const resposta = await fetch(
            "/api/CadastrarLocacao",
            {
                method: "POST",
                body: dados
            }
        );

        const resultado = await resposta.text();

        if (!resposta.ok) {

            throw new Error(resultado);

        }

        // CONFIRMAÇÃO
        alert(
            "LOCAÇÃO REALIZADA COM SUCESSO!\n\n" +
            `Veículo: ${document.getElementById("ParagrafoModeloLocacao").textContent}\n` +
            `Período: ${periodo} mês(es)\n` +
            `Valor mensal: ${FormataMoedaLocacao(PrecoMensalLocacao)}\n` +
            `Quantidade de pagamentos: ${quantidadeParcelas}\n` +
            `Valor de cada pagamento: ${FormataMoedaLocacao(valorParcela)}\n` +
            `Valor total: ${FormataMoedaLocacao(valorTotal)}\n` +
            `Pagamento: ${PagamentoLocacao}`
        );

    } catch (erro) {

        console.error("Erro ao realizar locação:", erro);

        alert(
            "Não foi possível realizar a locação.\n\n" +
            erro.message
        );

    }

}
