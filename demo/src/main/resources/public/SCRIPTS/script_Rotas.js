// ======================================================
// CONSULTAR CARRO
// ======================================================

async function ConsultarCarroPorID(id, atributo) {

    try {

        const resposta = await fetch(
            `/api/ConsultarCarroPorID/${encodeURIComponent(id)}/${encodeURIComponent(atributo)}`
        );

        if (!resposta.ok) {

            throw new Error(
                `Erro ao consultar carro: ${resposta.status}`
            );

        }

        const resultado = await resposta.text();

        return resultado;

    } catch (erro) {

        console.error(
            "Erro em ConsultarCarroPorID:",
            erro
        );

        throw erro;
    }
}


// ======================================================
// CONSULTAR CARRO DISPONÍVEL
// ======================================================

async function ConsultarCarroDisponivelPorID(id, atributo) {

    try {

        const resposta = await fetch(
            `/api/ConsultarCarroDisponivelPorID/${encodeURIComponent(id)}/${encodeURIComponent(atributo)}`
        );

        if (!resposta.ok) {

            throw new Error(
                `Erro ao consultar carro disponível: ${resposta.status}`
            );

        }

        const resultado = await resposta.text();

        return resultado;

    } catch (erro) {

        console.error(
            "Erro em ConsultarCarroDisponivelPorID:",
            erro
        );

        throw erro;
    }
}


// ======================================================
// CONSULTAR DESCONTO
// ======================================================

async function ConsultarDescontoPorID(id, atributo) {

    try {

        const resposta = await fetch(
            `/api/ConsultarDescontoPorID/${encodeURIComponent(id)}/${encodeURIComponent(atributo)}`
        );

        if (!resposta.ok) {

            throw new Error(
                `Erro ao consultar desconto: ${resposta.status}`
            );

        }

        const resultado = await resposta.text();

        return resultado;

    } catch (erro) {

        console.error(
            "Erro em ConsultarDescontoPorID:",
            erro
        );

        throw erro;
    }
}


// ======================================================
// VERIFICAR SESSÃO
// ======================================================

async function VerificaSessao() {

    try {

        const resposta = await fetch(
            "/api/VerificaSessao",
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (!resposta.ok) {

            throw new Error(
                `Erro ao verificar sessão: ${resposta.status}`
            );

        }

        return await resposta.json();

    } catch (erro) {

        console.error(
            "Erro ao verificar sessão:",
            erro
        );

        return {
            logado: false
        };
    }
}


// ======================================================
// VERIFICAR ACESSO À TELA
// ======================================================

async function VerificaAcessoTela(TelaDesejada) {

    try {

        const sessao = await VerificaSessao();

        if (sessao.logado === true) {

            MudaTela(TelaDesejada);

        } else {

            AbreLogin();

        }

    } catch (erro) {

        console.error(
            "Erro ao verificar acesso à tela:",
            erro
        );

    }
}