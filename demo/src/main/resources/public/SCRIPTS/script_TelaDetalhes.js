//LÓGICA DE PERSONALIZAR A TELA DE DETALHES:

document.addEventListener("DOMContentLoaded", () => {

    const IDdetalhes = sessionStorage.getItem("IDdetalhes");

    if (IDdetalhes !== null) {
        PersonalizaDetalhes(IDdetalhes);
    }

});

document.addEventListener("DOMContentLoaded", () => {
    PersonalizaDetalhes(IDdetalhes);
});

async function PersonalizaDetalhes(id) {

    try {

        let modelo = await ConsultarCarroPorID(id, "modelo_carro");
        let TipoMotor = await ConsultarCarroPorID(id, "tipoMotor_carro");
        let potenciaMotor_carro = await ConsultarCarroPorID(id, "potenciaMotor_carro");
        let numDeCilindros_carro = await ConsultarCarroPorID(id, "numDeCilindros_carro");
        let ano = await ConsultarCarroDisponivelPorID(id, "ano_carroDisponivel");
        let cor = await ConsultarCarroDisponivelPorID(id, "cor_carroDisponivel"); 
        let preco = await ConsultarCarroDisponivelPorID(id, "preco_carroDisponivel");
        let nota = await ConsultarCarroDisponivelPorID(id, "nota_carroDisponivel");

        console.log("Preço original:", preco);

        let precoFormatado = Number(preco).toLocaleString("pt-BR", {
            minimumFractionDigits: 2,
            maximumFractionDigits: 2
        });
        precoFormatado = precoFormatado.replace(",", ".");
        
        document.getElementById("DivDetalhesImagem")
        .style.backgroundImage = `url('/imagens/${modelo}/${modelo}.png')`;

        document.getElementById("ParagrafoMelhorForma")
        .innerText = `Escolha a melhor forma de ter o seu ${modelo}`;

        document.getElementById("ParagrafoModelo")
        .innerText = modelo;

        document.getElementById("ParagrafoAnoeCor")
        .innerText = `${modelo} • ${cor}`

        document.getElementById("ParagrafoPreço")
        .innerText = `R$ ${precoFormatado}`;

        document.getElementById("ParagrafoValorCombustivel")
        .innerText = TipoMotor;

        document.getElementById("ParagrafoValorPotencia")
        .innerText = potenciaMotor_carro;

        document.getElementById("ParagrafoValorCilindros")
        .innerText = numDeCilindros_carro;

        document.getElementById("ParagrafoValorAvaliacao")
        .innerText = nota;


    } catch (erro) {

        console.error("Erro ao personalizar detalhes:", erro);
    }

    // CONSULTA O PREÇO ORIGINAL
    let preco = Number(
        await ConsultarCarroDisponivelPorID(
            id,
            "preco_carroDisponivel"
        )
    );

    // CONSULTA O ID DO DESCONTO
    let IDDesconto = await ConsultarCarroDisponivelPorID(
        id,
        "desconto_id_desconto_pk"
    );

    // ELEMENTOS DO DESCONTO
    const DivDesconto = document.getElementById("DivDesconto");
    const ParagrafoDesconto = document.getElementById("ParagrafoDesconto");
    const ParagrafoPreço = document.getElementById("ParagrafoPreço");

    // VERIFICA SE EXISTE DESCONTO
    if (IDDesconto !== "null" && IDDesconto !== null && IDDesconto !== "") {

        const porcentagem = Number(
            await ConsultarDescontoPorID(
                IDDesconto,
                "porcentagem_desconto"
            )
        );

        if (Number.isFinite(porcentagem) && porcentagem > 0) {

            const precoDesconto = preco * (1 - porcentagem / 100);

            DivDesconto.style.display = "flex";

            ParagrafoDesconto.innerText = `-${porcentagem}%`;

            ParagrafoPreço.innerHTML = `
                <span style="
                    font-size: 22px;
                    color: gray;
                    text-decoration: line-through;
                ">
                    R$ ${FormataMoedaOferta(preco)}
                </span>

                <br>

                R$ ${FormataMoedaOferta(precoDesconto)}
            `;

        } else {

            DivDesconto.style.display = "none";

            ParagrafoPreço.innerText =
                `R$ ${FormataMoedaOferta(preco)}`;
        }

    } else {

        DivDesconto.style.display = "none";

        ParagrafoPreço.innerText =
            `R$ ${FormataMoedaOferta(preco)}`;
    }
}