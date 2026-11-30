
// LÓGICA DE PERSONALIZAR A TELA DE DETALHES

document.addEventListener("DOMContentLoaded", () => {

    const IDdetalhes = sessionStorage.getItem("IDdetalhes");

    if (IDdetalhes !== null) {
        PersonalizaDetalhes(IDdetalhes);
    }

    AtualizaUsuarioCabecario();

});


async function PersonalizaDetalhes(id) {

    try {

        // ======================================================
        // CONSULTA DADOS DO CARRO
        // ======================================================

        const modelo = await ConsultarCarroPorID(
            id,
            "modelo_carro"
        );

        const TipoMotor = await ConsultarCarroPorID(
            id,
            "tipoMotor_carro"
        );

        const potenciaMotor_carro = await ConsultarCarroPorID(
            id,
            "potenciaMotor_carro"
        );

        const numDeCilindros_carro = await ConsultarCarroPorID(
            id,
            "numDeCilindros_carro"
        );

        const ano = await ConsultarCarroDisponivelPorID(
            id,
            "ano_carroDisponivel"
        );

        const cor = await ConsultarCarroDisponivelPorID(
            id,
            "cor_carroDisponivel"
        );

        const preco = Number(
            await ConsultarCarroDisponivelPorID(
                id,
                "preco_carroDisponivel"
            )
        );


        // ======================================================
        // ELEMENTOS DA TELA
        // ======================================================

        const DivDetalhesImagem =
            document.getElementById("DivDetalhesImagem");

        const ParagrafoMelhorForma =
            document.getElementById("ParagrafoMelhorForma");

        const ParagrafoModelo =
            document.getElementById("ParagrafoModelo");

        const ParagrafoAnoeCor =
            document.getElementById("ParagrafoAnoeCor");

        const ParagrafoPreço =
            document.getElementById("ParagrafoPreço");

        const ParagrafoValorCombustivel =
            document.getElementById("ParagrafoValorCombustivel");

        const ParagrafoValorPotencia =
            document.getElementById("ParagrafoValorPotencia");

        const ParagrafoValorCilindros =
            document.getElementById("ParagrafoValorCilindros");


        // ======================================================
        // IMAGEM
        // ======================================================

        DivDetalhesImagem.style.backgroundImage =
            `url('/imagens/${modelo}/${modelo}.png')`;


        // ======================================================
        // INFORMAÇÕES PRINCIPAIS
        // ======================================================

        ParagrafoMelhorForma.innerText =
            `Escolha a melhor forma de ter o seu ${modelo}`;

        ParagrafoModelo.innerText = modelo;

        ParagrafoAnoeCor.innerText =
            `${modelo} • ${ano} • ${cor}`;

        ParagrafoValorCombustivel.innerText =
            TipoMotor;

        ParagrafoValorPotencia.innerText =
            potenciaMotor_carro;

        ParagrafoValorCilindros.innerText =
            numDeCilindros_carro;


        console.log("Preço original:", preco);


        // ======================================================
        // ELEMENTOS DO DESCONTO
        // ======================================================

        const DivDesconto =
            document.getElementById("DivDesconto");

        const ParagrafoDesconto =
            document.getElementById("ParagrafoDesconto");


        // ======================================================
        // CONSULTA O ID DO DESCONTO
        // ======================================================

        let IDDesconto = null;

        try {

            IDDesconto =
                await ConsultarCarroDisponivelPorID(
                    id,
                    "desconto_id_desconto_pk"
                );

        } catch (erro) {

            /*
             * Se o carro não possui desconto, o backend pode
             * retornar 404.
             *
             * Nesse caso não é um erro da tela.
             * Apenas significa que o carro não possui promoção.
             */

            console.log(
                "Carro sem desconto. Será utilizado o preço normal."
            );

            IDDesconto = null;
        }


        // ======================================================
        // VERIFICA SE EXISTE DESCONTO
        // ======================================================

        if (
            IDDesconto !== null &&
            IDDesconto !== undefined &&
            IDDesconto !== "" &&
            IDDesconto !== "null"
        ) {

            const porcentagem = Number(
                await ConsultarDescontoPorID(
                    IDDesconto,
                    "porcentagem_desconto"
                )
            );


            // ==================================================
            // EXISTE DESCONTO VÁLIDO
            // ==================================================

            if (
                Number.isFinite(porcentagem) &&
                porcentagem > 0
            ) {

                const precoDesconto =
                    preco * (1 - porcentagem / 100);


                DivDesconto.style.display = "flex";

                ParagrafoDesconto.innerText =
                    `-${porcentagem}%`;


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

            }

            // ==================================================
            // ID EXISTE, MAS DESCONTO NÃO É VÁLIDO
            // ==================================================

            else {

                DivDesconto.style.display = "none";

                ParagrafoPreço.innerText =
                    `R$ ${FormataMoedaOferta(preco)}`;

            }

        }

        // ======================================================
        // NÃO EXISTE DESCONTO
        // ======================================================

        else {

            DivDesconto.style.display = "none";

            ParagrafoPreço.innerText =
                `R$ ${FormataMoedaOferta(preco)}`;

        }


    } catch (erro) {

        console.error(
            "Erro ao personalizar detalhes:",
            erro
        );

    }
}