// LÓGICA MUDA TELA:

let Janela;

function MudaTela(TelaDesejada, id = null) {
    if (!TelaDesejada) return;

    if (id !== null) {
        sessionStorage.setItem("IDdetalhes", id);
    }

    Janela = window.open(`/TELAS/${TelaDesejada}.html`, "_blank");

    if (Janela) {
        Janela.focus();
    }
}








// LÓGICA PERSONALIZAR DADOS DA ESTEIRA DA TELA INICIAL:

async function AtualizaCarros_Categorias(i) {

    let modelo = await ConsultarCarroPorID(i, "modelo_carro");
    let Paragrafo = document.getElementById(`ParagrafoCarro${i}`)

    document.getElementById(`DivCarro_${i}`).style.backgroundImage = `url('/imagens/${modelo}/${modelo}.png')`;

    if (Paragrafo) {
        Paragrafo.innerText = modelo;
    }
}

for (let i = 1; i <= 21; i++) {

    const Div = document.getElementById(`DivCarro_${i}`);

    if (Div) {

        const Observador = new IntersectionObserver((entradas) => {

            if (entradas[0].isIntersecting) {
                AtualizaCarros_Categorias(i);
            }

        });

        Observador.observe(Div);
    }
}








// LOGIIXA DE OFERTAS:

window.addEventListener("DOMContentLoaded", async () => {
    await PersonalizaTelaOfertas();
});

async function PersonalizaTelaOfertas() {

    const IDsCarros = [1, 2, 3, 4];

    try {

        for (let i = 0; i < IDsCarros.length; i++) {

            const ID = IDsCarros[i];
            const NumeroOferta = i + 1;

            // CONSULTA O MODELO DO CARRO
            const modelo = await ConsultarCarroPorID(
                ID,
                "modelo_carro"
            );

            // CONSULTA O PREÇO ORIGINAL
            const precoOriginal = Number(
                await ConsultarCarroDisponivelPorID(
                    ID,
                    "preco_carroDisponivel"
                )
            );

            // CONSULTA O ID DO DESCONTO ASSOCIADO AO CARRO
            const IDDesconto = await ConsultarCarroDisponivelPorID(
                ID,
                "desconto_id_desconto_pk"
            );

            // CONSULTA A PORCENTAGEM DO DESCONTO
            const porcentagem = Number(
                await ConsultarDescontoPorID(
                    IDDesconto,
                    "porcentagem_desconto"
                )
            );

            // CALCULA O PREÇO COM DESCONTO
            const precoDesconto =
                precoOriginal * (1 - porcentagem / 100);

            // PREENCHE A IMAGEM DO CARRO
            document.getElementById(
                `DivImagemCarro_Oferta${NumeroOferta}`
            ).style.backgroundImage =
                `url('/imagens/${encodeURIComponent(modelo)}/${encodeURIComponent(modelo)}.png')`;

            // PREENCHE O MODELO
            document.getElementById(
                `ParagrafoModeloCarro${NumeroOferta}`
            ).innerText = modelo;

            // PREENCHE O PREÇO ORIGINAL
            document.getElementById(
                `ParagrafoPreçoNormal_Carro${NumeroOferta}`
            ).innerText =
                `De R$ ${FormataMoedaOferta(precoOriginal)}`;

            // PREENCHE O PREÇO COM DESCONTO
            document.getElementById(
                `ParagrafoPreçoDesconto_Carro${NumeroOferta}`
            ).innerText =
                `POR R$ ${FormataMoedaOferta(precoDesconto)}`;

        }

    } catch (erro) {

        console.error(
            "Erro ao personalizar ofertas:",
            erro
        );

    }
}


function FormataMoedaOferta(valor) {

    return Number(valor).toLocaleString("pt-BR", {
        minimumFractionDigits: 2,
        maximumFractionDigits: 2
    });

}









if ("scrollRestoration" in history) {
    history.scrollRestoration = "manual";
}

window.addEventListener("load", () => {
    window.scrollTo(0, 0);
});







// LÓGICA VOLTA AO TOPO DO RODAPÉ

function VoltaTopo(){
    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}








function IrParaOfertas() {

    const elemento = document.getElementById("ParagrafoOferta");

    const posicao = elemento.getBoundingClientRect().top
        + window.scrollY - 110;

    window.scrollTo({
        top: posicao,
        behavior: "smooth"
    });

    Menu();
}







function IrParaCreditos() {
    const elemento = document.getElementById("DivRodapé");

    const posicao = elemento.getBoundingClientRect().top
        + window.scrollY - 150;

    window.scrollTo({
        top: posicao,
        behavior: "smooth"
    });

    Menu();
}







function IrParaCategorias() {
    const elemento = document.getElementById("DivPainelCarros");

    const posicao = elemento.getBoundingClientRect().top
        + window.scrollY + 20;

    window.scrollTo({
        top: posicao,
        behavior: "smooth"
    });

    Menu();
}







function Biografia(momento) {
    const elemento = document.getElementById("ParagrafoBiografia");

    const posicao = elemento.getBoundingClientRect().top + window.scrollY - 150;

    window.scrollTo({
        top: posicao,
        behavior: "smooth"
    });

    if(momento == 0){
        Menu();
    }
}







// LÓGICA ESTEIRA DE CARROS:

let idAnterior = 0;
let CategoriaAtual = 0;

function SelecionouCategoria(id){
    CategoriaAtual = id;

    if(CategoriaAtual == 0)
    {
        document.getElementById("DivCategoriaAnterior").style.display = "none"
    }
    else
    {
        document.getElementById("DivCategoriaAnterior").style.display = "flex"
    }


    if(CategoriaAtual == 7)
    {
        document.getElementById("DivCategoriaSeguinte").style.display = "none"
    }
    else
    {
        document.getElementById("DivCategoriaSeguinte").style.display = "flex"
    }

    if(CategoriaAtual >= 0)
    {
        document.getElementById(`${CategoriaAtual}`)
        .style.animation = "CategoriaSelecionada 0s linear forwards"
    }

    if(idAnterior >= 0 && idAnterior != CategoriaAtual)
    {
        document.getElementById(`${idAnterior}`)
        .style.animation = "CategoriaNaoSelecionada 0s linear forwards"
    }
    idAnterior = CategoriaAtual;
}

if (document.getElementById("DivCategoriaAnterior")) {
    SelecionouCategoria(0);
}


let posicaoEsteira = 0;

function CategoriaAnterior(){
    let aux = CategoriaAtual - 1;

    if(aux >= 0){SelecionouCategoria(aux);}

    if(aux > 0)
    {
        posicaoEsteira += 1335;

        document.getElementById("DivEsteira").style.transform =
            `translateX(${posicaoEsteira}px)`;
    }
}

function CategoriaSeguinte(){
    let aux = CategoriaAtual + 1;

    if(aux >= 0 && aux < 8)
    {
        SelecionouCategoria(aux);

        if(aux > 1){posicaoEsteira -= 1335;}

        document.getElementById("DivEsteira").style.transform =
            `translateX(${posicaoEsteira}px)`;
    }
}