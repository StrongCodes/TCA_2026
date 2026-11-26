// LÓGICA PARA CONSULTAR OS METODOS DAS CLASSES COM ROTAS:

async function ConsultarCarroPorID(ID, AtributoDesejado) {

    const resposta = await fetch(
        `/api/ConsultarCarroPorID/${ID}/${AtributoDesejado}`
    );

    if (!resposta.ok) {
        throw new Error("Erro ao consultar carro");
    }

    const Resultado = await resposta.text();

    return Resultado;
}

async function ConsultarCarroDisponivelPorID(ID, AtributoDesejado) {

    const resposta = await fetch(
        `/api/ConsultarCarroDisponivelPorID/${ID}/${AtributoDesejado}`
    );

    if (!resposta.ok) {
        throw new Error("Erro ao consultar carro");
    }

    const Resultado = await resposta.text();

    return Resultado;
}

async function ConsultarDescontoPorID(ID, AtributoDesejado) {

    const resposta = await fetch(
        `/api/ConsultarDescontoPorID/${ID}/${AtributoDesejado}`
    );

    if (!resposta.ok) {
        throw new Error("Erro ao consultar desconto");
    }

    const Resultado = await resposta.text();

    return Resultado;
}