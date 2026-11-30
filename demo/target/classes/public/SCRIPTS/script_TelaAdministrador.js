
/// ======================================================
// CONFIGURAÇÕES DAS ÁREAS ADMINISTRATIVAS
// ======================================================

const AreasAdministrador = {

    carros: {
        titulo: "CARROS",
        descricao: "Gerencie os modelos cadastrados no sistema.",
        tituloLista: "Veículos cadastrados",
        descricaoLista: "Consulte e gerencie os modelos da loja.",
        cabecalho: `
            <tr>
                <th>ID</th>
                <th>MODELO</th>
                <th>POTÊNCIA</th>
                <th>MOTOR</th>
                <th>CILINDROS</th>
                <th>AÇÕES</th>
            </tr>
        `,
        botao: "+ CADASTRAR CARRO",
        mostrarBotao: true
    },

    disponiveis: {
        titulo: "DISPONÍVEIS",
        descricao: "Gerencie os veículos disponíveis para compra.",
        tituloLista: "Veículos disponíveis",
        descricaoLista: "Gerencie ano, cor, preço e disponibilidade.",
        cabecalho: `
            <tr>
                <th>ID</th>
                <th>MODELO</th>
                <th>ANO</th>
                <th>COR</th>
                <th>PREÇO</th>
                <th>DISPONIBILIDADE</th>
                <th>AÇÕES</th>
            </tr>
        `,
        botao: "+ CADASTRAR DISPONÍVEL",
        mostrarBotao: true
    },

    descontos: {
        titulo: "DESCONTOS",
        descricao: "Gerencie as ofertas e condições promocionais.",
        tituloLista: "Descontos cadastrados",
        descricaoLista: "Consulte porcentagens e períodos de validade.",
        cabecalho: `
            <tr>
                <th>ID</th>
                <th>DESCONTO</th>
                <th>DATA INICIAL</th>
                <th>DATA FINAL</th>
                <th>AÇÕES</th>
            </tr>
        `,
        botao: "+ CADASTRAR DESCONTO",
        mostrarBotao: true
    },

    registros: {
        titulo: "REGISTROS",
        descricao: "Acompanhe as ações realizadas no gerenciamento.",
        tituloLista: "Histórico de gerenciamento",
        descricaoLista: "Consulte os registros administrativos.",
        cabecalho: `
            <tr>
                <th>CATEGORIA</th>
                <th>AÇÃO REALIZADA</th>
                <th>ADMINISTRADOR</th>
                <th>DATA</th>
                <th>HORÁRIO</th>
            </tr>
        `,
        botao: "",
        mostrarBotao: false
    }

};



// ======================================================
// VARIÁVEIS GLOBAIS
// ======================================================

let AreaAdministradorAtiva = "carros";

let CarrosAdministrador = [];
let CarrosDisponiveisAdministrador = [];
let DescontosAdministrador = [];


// ======================================================
// FUNÇÕES AUXILIARES
// ======================================================


// ESCAPAR TEXTO HTML
function EscaparHTML(valor) {

    return String(valor ?? "").replace(/[&<>"']/g, caractere => {

        const caracteres = {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#039;"
        };

        return caracteres[caractere];
    });
}


// FORMATAR DATA
function FormatarDataAdministrador(data) {

    if (!data) {
        return "";
    }

    const partes = String(data).split("-");

    if (partes.length !== 3) {
        return data;
    }

    return `${partes[2]}/${partes[1]}/${partes[0]}`;
}


// FORMATAR MOEDA
function FormatarMoedaAdministrador(valor) {

    return Number(valor || 0).toLocaleString(
        "pt-BR",
        {
            style: "currency",
            currency: "BRL"
        }
    );
}


// ======================================================
// ABRIR ÁREA ADMINISTRATIVA
// ======================================================


function AbrirAreaAdministrador(area) {

    const configuracao = AreasAdministrador[area];

    if (!configuracao) {
        return;
    }

    AreaAdministradorAtiva = area;

    // ATUALIZAR MENU
    document.querySelectorAll(".OpcaoMenu").forEach(item => {

        item.classList.remove("ativa");

        if (item.dataset.area === area) {
            item.classList.add("ativa");
        }

    });

    // ATUALIZAR TÍTULO E DESCRIÇÃO PRINCIPAL
    document.getElementById("TituloAreaAdministrador").textContent =
        configuracao.titulo;

    document.getElementById("DescricaoAreaAdministrador").textContent =
        configuracao.descricao;

    // ATUALIZAR TÍTULO E DESCRIÇÃO DA LISTA
    document.getElementById("TituloListaAdministrador").textContent =
        configuracao.tituloLista;

    document.getElementById("DescricaoListaAdministrador").textContent =
        configuracao.descricaoLista;

    // ATUALIZAR BOTÃO DE CADASTRO
    const botaoCadastrar = document.getElementById(
        "BotaoCadastrarAdministrador"
    );

    botaoCadastrar.textContent = configuracao.botao;

    botaoCadastrar.style.display = configuracao.mostrarBotao
        ? "block"
        : "none";

    // CARREGAR DADOS
    if (area === "carros") {

        CarregarCarrosAdministrador();

    } else if (area === "disponiveis") {

        CarregarDisponiveisAdministrador();

    } else if (area === "descontos") {

        CarregarDescontosAdministrador();

    } else if (area === "registros") {

        CarregarRegistrosAdministrador();

    }
}



// ======================================================
// AÇÃO DO BOTÃO CADASTRAR
// ======================================================

function AcaoCadastrarAdministrador() {

    if (AreaAdministradorAtiva === "carros") {

        ExibirFormularioCarro();

    } else if (AreaAdministradorAtiva === "disponiveis") {

        ExibirFormularioDisponivel();

    } else if (AreaAdministradorAtiva === "descontos") {

        ExibirFormularioDesconto();

    }
}


// ======================================================
// HISTÓRICO DE GERENCIAMENTO
// ======================================================


// CARREGAR REGISTROS
async function CarregarRegistrosAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    painel.innerHTML = `
        <div class="EstadoInicial">
            <h3>Carregando histórico...</h3>
        </div>
    `;

    try {

        const resposta = await fetch(
            "/api/Administrador/Registros",
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        const Registros = await resposta.json();

        ExibirRegistrosAdministrador(Registros);

    } catch (erro) {

        console.error("Erro ao carregar histórico:", erro);

        painel.innerHTML = `
            <div class="EstadoInicial">
                <h3>Não foi possível carregar o histórico.</h3>
                <p>Verifique a conexão com o servidor.</p>
            </div>
        `;
    }
}


// EXIBIR REGISTROS
function ExibirRegistrosAdministrador(Registros) {

    const painel = document.querySelector(".PainelTabela");

    if (!Registros || Registros.length === 0) {

        painel.innerHTML = `
            <div class="EstadoInicial">
                <span class="EstadoInicialIcone">▣</span>
                <h3>Nenhum registro encontrado</h3>
                <p>As ações administrativas aparecerão aqui.</p>
            </div>
        `;

        return;
    }

    let linhas = "";

    Registros.forEach(registro => {

        const dataFormatada = FormatarDataAdministrador(registro.data);

        const horaFormatada = String(registro.hora ?? "").substring(0, 8);

        linhas += `
            <tr>
                <td>${EscaparHTML(registro.categoria)}</td>
                <td>${EscaparHTML(registro.descricao)}</td>
                <td>${EscaparHTML(registro.administrador)}</td>
                <td>${EscaparHTML(dataFormatada)}</td>
                <td>${EscaparHTML(horaFormatada)}</td>
            </tr>
        `;
    });

    painel.innerHTML = `
        <div class="TabelaResponsiva">

            <table class="TabelaAdministrador">

                <thead>
                    ${AreasAdministrador.registros.cabecalho}
                </thead>

                <tbody>
                    ${linhas}
                </tbody>

            </table>

        </div>
    `;
}


// ======================================================
// CARROS
// ======================================================


// CARREGAR CARROS
async function CarregarCarrosAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    painel.innerHTML = `
        <div class="EstadoInicial">
            <h3>Carregando veículos...</h3>
        </div>
    `;

    try {

        const resposta = await fetch(
            "/api/Administrador/Carros",
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        CarrosAdministrador = await resposta.json();

        ExibirCarrosAdministrador();

    } catch (erro) {

        console.error("Erro ao carregar carros:", erro);

        painel.innerHTML = `
            <div class="EstadoInicial">
                <h3>Não foi possível carregar os veículos.</h3>
                <p>Verifique a conexão com o servidor.</p>
            </div>
        `;
    }
}


// EXIBIR CARROS
function ExibirCarrosAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    if (CarrosAdministrador.length === 0) {

        painel.innerHTML = `
            <div class="EstadoInicial">
                <span class="EstadoInicialIcone">▣</span>
                <h3>Nenhum carro cadastrado</h3>
                <p>Utilize o botão acima para cadastrar o primeiro modelo.</p>
            </div>
        `;

        return;
    }

    let linhas = "";

    CarrosAdministrador.forEach(carro => {

        const id = Number(carro.id_carro_pk);

        linhas += `
            <tr>
                <td>${EscaparHTML(id)}</td>

                <td>${EscaparHTML(carro.modelo_carro)}</td>

                <td>${EscaparHTML(carro.potencia_motor ?? carro.Potencia_motor)} CV</td>

                <td>${EscaparHTML(carro.tipo_motor ?? carro.Tipo_motor)}</td>

                <td>${EscaparHTML(carro.numDeCilindros_motor ?? carro.NumDeCilindros_motor)}</td>

                <td>
                    <button
                        class="BotaoEditar"
                        onclick="EditarCarroAdministrador(${id})">
                        EDITAR
                    </button>

                    <button
                        class="BotaoExcluir"
                        onclick="ExcluirCarroAdministrador(${id})">
                        EXCLUIR
                    </button>
                </td>
            </tr>
        `;
    });

    painel.innerHTML = `
        <div class="TabelaResponsiva">

            <table class="TabelaAdministrador">

                <thead>
                    ${AreasAdministrador.carros.cabecalho}
                </thead>

                <tbody>
                    ${linhas}
                </tbody>

            </table>

        </div>
    `;
}


// FORMULÁRIO DE CARRO
function ExibirFormularioCarro(carro = null) {

    const painel = document.querySelector(".PainelTabela");

    const Editando = carro !== null;

    painel.innerHTML = `

        <div class="FormularioAdministrador">

            <h3>${Editando ? "EDITAR CARRO" : "CADASTRAR CARRO"}</h3>

            <form id="FormularioCarroAdministrador"
                  onsubmit="SalvarCarroAdministrador(event, ${Editando ? Number(carro.id_carro_pk) : "null"})">

                <label>Modelo</label>

                <input
                    type="text"
                    name="modelo"
                    required
                    maxlength="150"
                    value="${EscaparHTML(carro?.modelo_carro ?? "")}"
                    placeholder="Ex: Toyota Corolla">

                <label>Potência do motor (CV)</label>

                <input
                    type="number"
                    name="potencia"
                    required
                    min="0"
                    step="0.01"
                    value="${EscaparHTML(carro?.potencia_motor ?? carro?.Potencia_motor ?? "")}"
                    placeholder="Ex: 150">

                <label>Tipo de motor</label>

                <select name="tipoMotor" required>

                    <option value="">Selecione</option>

                    ${["Flex", "Gasolina", "Diesel", "Elétrico", "Híbrido"].map(tipo => `
                        <option
                            value="${tipo}"
                            ${(carro?.tipo_motor ?? carro?.Tipo_motor) === tipo ? "selected" : ""}>
                            ${tipo}
                        </option>
                    `).join("")}

                </select>

                <label>Número de cilindros</label>

                <input
                    type="number"
                    name="cilindros"
                    required
                    min="0"
                    value="${EscaparHTML(carro?.numDeCilindros_motor ?? carro?.NumDeCilindros_motor ?? "")}"
                    placeholder="Ex: 4">

                <div class="AcoesFormulario">

                    <button type="submit" class="BotaoPrincipal">
                        ${Editando ? "SALVAR ALTERAÇÕES" : "CADASTRAR"}
                    </button>

                    <button
                        type="button"
                        class="BotaoCancelar"
                        onclick="CarregarCarrosAdministrador()">
                        CANCELAR
                    </button>

                </div>

            </form>

        </div>
    `;
}


// SALVAR CARRO
async function SalvarCarroAdministrador(event, id = null) {

    event.preventDefault();

    const formulario = document.getElementById(
        "FormularioCarroAdministrador"
    );

    const dados = new URLSearchParams(
        new FormData(formulario)
    );

    const Editando = id !== null;

    try {

        const resposta = await fetch(
            Editando
                ? `/api/Administrador/Carros/${id}`
                : "/api/Administrador/Carros",
            {
                method: Editando ? "PUT" : "POST",
                credentials: "same-origin",
                headers: {
                    "Content-Type":
                        "application/x-www-form-urlencoded"
                },
                body: dados
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {

            const erroServidor =
                await resposta.text();

            console.error(
                "ERRO RETORNADO PELO SERVIDOR:",
                erroServidor
            );

            throw new Error(
                erroServidor ||
                "Erro ao cadastrar carro"
            );
        }

        alert(
            Editando
                ? "Carro atualizado com sucesso!"
                : "Carro cadastrado com sucesso!"
        );

        await CarregarCarrosAdministrador();

    } catch (erro) {

        console.error(
            "ERRO AO SALVAR CARRO:",
            erro
        );

        alert(
            "Não foi possível salvar o carro."
        );
    }
}

// EDITAR CARRO
function EditarCarroAdministrador(id) {

    const carro = CarrosAdministrador.find(
        item => Number(item.id_carro_pk) === Number(id)
    );

    if (!carro) {
        alert("Carro não encontrado.");
        return;
    }

    ExibirFormularioCarro(carro);
}


// EXCLUIR CARRO
async function ExcluirCarroAdministrador(id) {

    const confirmar = confirm(
        "Tem certeza de que deseja excluir este modelo?"
    );

    if (!confirmar) return;

    try {

        const resposta = await fetch(
            `/api/Administrador/Carros/${id}`,
            {
                method: "DELETE",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        alert("Carro excluído com sucesso!");

        await CarregarCarrosAdministrador();

    } catch (erro) {

        console.error(erro);

        alert(
            "Não foi possível excluir este carro. Verifique se ele está relacionado a outros registros."
        );
    }
}


// ======================================================
// VEÍCULOS DISPONÍVEIS
// ======================================================


// CARREGAR DISPONÍVEIS
async function CarregarDisponiveisAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    painel.innerHTML = `
        <div class="EstadoInicial">
            <h3>Carregando veículos disponíveis...</h3>
        </div>
    `;

    try {

        const resposta = await fetch(
            "/api/Administrador/Disponiveis",
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        CarrosDisponiveisAdministrador = await resposta.json();

        ExibirDisponiveisAdministrador();

    } catch (erro) {

        console.error("Erro ao carregar disponíveis:", erro);

        painel.innerHTML = `
            <div class="EstadoInicial">
                <h3>Não foi possível carregar os veículos disponíveis.</h3>
                <p>Verifique a conexão com o servidor.</p>
            </div>
        `;
    }
}


// EXIBIR DISPONÍVEIS
function ExibirDisponiveisAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    if (CarrosDisponiveisAdministrador.length === 0) {

        painel.innerHTML = `
            <div class="EstadoInicial">
                <h3>Nenhum veículo disponível cadastrado</h3>
                <p>Utilize o botão acima para cadastrar um veículo.</p>
            </div>
        `;

        return;
    }

    let linhas = "";

    CarrosDisponiveisAdministrador.forEach(carro => {

        const id = Number(carro.id_carro_pk);

        linhas += `
            <tr>
                <td>${EscaparHTML(id)}</td>

                <td>${EscaparHTML(carro.modelo_carro)}</td>

                <td>${EscaparHTML(carro.ano_carro)}</td>

                <td>${EscaparHTML(carro.cor_carro)}</td>

                <td>${FormatarMoedaAdministrador(carro.preco_carroDisponivel)}</td>

                <td>
                    ${carro.disponibilidade_carro ? "Disponível" : "Indisponível"}
                </td>

                <td>
                    <button
                        class="BotaoEditar"
                        onclick="EditarDisponivelAdministrador(${id})">
                        EDITAR
                    </button>

                    <button
                        class="BotaoExcluir"
                        onclick="ExcluirDisponivelAdministrador(${id})">
                        EXCLUIR
                    </button>
                </td>
            </tr>
        `;
    });

    painel.innerHTML = `
        <div class="TabelaResponsiva">

            <table class="TabelaAdministrador">

                <thead>
                    ${AreasAdministrador.disponiveis.cabecalho}
                </thead>

                <tbody>
                    ${linhas}
                </tbody>

            </table>

        </div>
    `;
}


// GARANTIR QUE OS CARROS ESTEJAM CARREGADOS
async function GarantirCarrosCarregados() {

    if (CarrosAdministrador.length > 0) {
        return;
    }

    const resposta = await fetch(
        "/api/Administrador/Carros",
        {
            method: "GET",
            credentials: "same-origin"
        }
    );

    if (resposta.status === 401) {
        window.location.replace("/");
        throw new Error("Sessão administrativa encerrada.");
    }

    if (!resposta.ok) {
        throw new Error("Não foi possível carregar os carros.");
    }

    CarrosAdministrador = await resposta.json();
}


// FORMULÁRIO DE DISPONÍVEL
async function ExibirFormularioDisponivel(carro = null) {

    const painel = document.querySelector(".PainelTabela");

    const Editando = carro !== null;

    try {

        await GarantirCarrosCarregados();

        if (!Editando && CarrosAdministrador.length === 0) {
            alert("Cadastre um modelo de carro antes de adicioná-lo aos disponíveis.");
            return;
        }

        const opcoesCarros = CarrosAdministrador.map(item => `
            <option
                value="${Number(item.id_carro_pk)}"
                ${Number(carro?.id_carro_pk) === Number(item.id_carro_pk) ? "selected" : ""}>
                ${EscaparHTML(item.modelo_carro)} (ID: ${item.id_carro_pk})
            </option>
        `).join("");

        painel.innerHTML = `

            <div class="FormularioAdministrador">

                <h3>${Editando ? "EDITAR VEÍCULO DISPONÍVEL" : "CADASTRAR VEÍCULO DISPONÍVEL"}</h3>

                <form id="FormularioDisponivelAdministrador"
                      onsubmit="SalvarDisponivelAdministrador(event, ${Editando ? Number(carro.id_carro_pk) : "null"})">

                    <label>Modelo do veículo</label>

                    <select
                        name="idCarro"
                        required
                        ${Editando ? "disabled" : ""}>

                        <option value="">Selecione um carro</option>

                        ${opcoesCarros}

                    </select>

                    ${Editando ? `
                        <input
                            type="hidden"
                            name="idCarro"
                            value="${Number(carro.id_carro_pk)}">
                    ` : ""}

                    <label>Ano</label>

                    <input
                        type="number"
                        name="ano"
                        required
                        min="1900"
                        max="2100"
                        value="${EscaparHTML(carro?.ano_carro ?? "")}"
                        placeholder="Ex: 2025">

                    <label>Cor</label>

                    <input
                        type="text"
                        name="cor"
                        required
                        maxlength="50"
                        value="${EscaparHTML(carro?.cor_carro ?? "")}"
                        placeholder="Ex: Preto">

                    <label>Preço (R$)</label>

                    <input
                        type="number"
                        name="preco"
                        required
                        min="0.01"
                        step="0.01"
                        value="${EscaparHTML(carro?.preco_carroDisponivel ?? "")}"
                        placeholder="Ex: 120000.00">

                    <label>Disponibilidade</label>

                    <select name="disponibilidade" required>

                        <option
                            value="true"
                            ${carro?.disponibilidade_carro ? "selected" : ""}>
                            Disponível
                        </option>

                        <option
                            value="false"
                            ${carro && !carro.disponibilidade_carro ? "selected" : ""}>
                            Indisponível
                        </option>

                    </select>

                    <label>ID do desconto (opcional)</label>

                    <input
                        type="number"
                        name="idDesconto"
                        min="1"
                        value="${EscaparHTML(carro?.id_desconto_pk ?? "")}"
                        placeholder="Deixe vazio caso não tenha desconto">

                    <div class="AcoesFormulario">

                        <button type="submit" class="BotaoPrincipal">
                            ${Editando ? "SALVAR ALTERAÇÕES" : "CADASTRAR"}
                        </button>

                        <button
                            type="button"
                            class="BotaoCancelar"
                            onclick="CarregarDisponiveisAdministrador()">
                            CANCELAR
                        </button>

                    </div>

                </form>

            </div>
        `;

    } catch (erro) {

        console.error(erro);

        alert("Não foi possível abrir o formulário.");
    }
}


// SALVAR DISPONÍVEL
async function SalvarDisponivelAdministrador(event, id = null) {

    event.preventDefault();

    const formulario = document.getElementById(
        "FormularioDisponivelAdministrador"
    );

    const dados = new URLSearchParams(
        new FormData(formulario)
    );

    if (!dados.get("idDesconto")) {
        dados.set("idDesconto", "");
    }

    const Editando = id !== null;

    try {

        const resposta = await fetch(
            Editando
                ? `/api/Administrador/Disponiveis/${id}`
                : "/api/Administrador/Disponiveis",
            {
                method: Editando ? "PUT" : "POST",
                credentials: "same-origin",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
                body: dados
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        alert(
            Editando
                ? "Veículo disponível atualizado com sucesso!"
                : "Veículo disponível cadastrado com sucesso!"
        );

        await CarregarDisponiveisAdministrador();

    } catch (erro) {

        console.error(erro);

        alert(
            "Não foi possível salvar o veículo disponível. Verifique os dados informados."
        );
    }
}


// EDITAR DISPONÍVEL
function EditarDisponivelAdministrador(id) {

    const carro = CarrosDisponiveisAdministrador.find(
        item => Number(item.id_carro_pk) === Number(id)
    );

    if (!carro) {
        alert("Veículo disponível não encontrado.");
        return;
    }

    ExibirFormularioDisponivel(carro);
}


// EXCLUIR DISPONÍVEL
async function ExcluirDisponivelAdministrador(id) {

    const confirmar = confirm(
        "Tem certeza de que deseja excluir este veículo dos disponíveis?"
    );

    if (!confirmar) return;

    try {

        const resposta = await fetch(
            `/api/Administrador/Disponiveis/${id}`,
            {
                method: "DELETE",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        alert("Veículo removido dos disponíveis com sucesso!");

        await CarregarDisponiveisAdministrador();

    } catch (erro) {

        console.error(erro);

        alert("Não foi possível excluir este veículo disponível.");
    }
}


// ======================================================
// DESCONTOS
// ======================================================


// CARREGAR DESCONTOS
async function CarregarDescontosAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    painel.innerHTML = `
        <div class="EstadoInicial">
            <h3>Carregando descontos...</h3>
        </div>
    `;

    try {

        const resposta = await fetch(
            "/api/Administrador/Descontos",
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        DescontosAdministrador = await resposta.json();

        ExibirDescontosAdministrador();

    } catch (erro) {

        console.error("Erro ao carregar descontos:", erro);

        painel.innerHTML = `
            <div class="EstadoInicial">
                <h3>Não foi possível carregar os descontos.</h3>
                <p>Verifique a conexão com o servidor.</p>
            </div>
        `;
    }
}


// EXIBIR DESCONTOS
function ExibirDescontosAdministrador() {

    const painel = document.querySelector(".PainelTabela");

    if (!DescontosAdministrador || DescontosAdministrador.length === 0) {

        painel.innerHTML = `
            <div class="EstadoInicial">
                <span class="EstadoInicialIcone">▣</span>
                <h3>Nenhum desconto cadastrado</h3>
                <p>Utilize o botão acima para cadastrar uma promoção.</p>
            </div>
        `;

        return;
    }

    let linhas = "";

    DescontosAdministrador.forEach(desconto => {

        const id = Number(desconto.id_desconto_pk);

        linhas += `
            <tr>

                <td>${EscaparHTML(id)}</td>

                <td>${EscaparHTML(desconto.porcentagem_desconto)}%</td>

                <td>${EscaparHTML(FormatarDataAdministrador(desconto.data_inicio_desconto))}</td>

                <td>${EscaparHTML(FormatarDataAdministrador(desconto.data_final_desconto))}</td>

                <td>

                    <button
                        class="BotaoEditar"
                        onclick="EditarDescontoAdministrador(${id})">
                        EDITAR
                    </button>

                    <button
                        class="BotaoExcluir"
                        onclick="ExcluirDescontoAdministrador(${id})">
                        EXCLUIR
                    </button>

                </td>

            </tr>
        `;
    });

    painel.innerHTML = `
        <div class="TabelaResponsiva">

            <table class="TabelaAdministrador">

                <thead>
                    ${AreasAdministrador.descontos.cabecalho}
                </thead>

                <tbody>
                    ${linhas}
                </tbody>

            </table>

        </div>
    `;
}


// FORMULÁRIO DE DESCONTO
function ExibirFormularioDesconto(desconto = null) {

    const painel = document.querySelector(".PainelTabela");

    const Editando = desconto !== null;

    painel.innerHTML = `

        <div class="FormularioAdministrador">

            <h3>${Editando ? "EDITAR DESCONTO" : "CADASTRAR DESCONTO"}</h3>

            <form
                id="FormularioDescontoAdministrador"
                onsubmit="SalvarDescontoAdministrador(event, ${Editando ? Number(desconto.id_desconto_pk) : "null"})">

                <label>Porcentagem do desconto (%)</label>

                <input
                    type="number"
                    name="porcentagem"
                    required
                    min="0.01"
                    max="100"
                    step="0.01"
                    value="${EscaparHTML(desconto?.porcentagem_desconto ?? "")}"
                    placeholder="Ex: 15">

                <label>Data inicial</label>

                <input
                    type="date"
                    name="dataInicio"
                    value="${EscaparHTML(desconto?.data_inicio_desconto ?? "")}">

                <label>Data final</label>

                <input
                    type="date"
                    name="dataFinal"
                    value="${EscaparHTML(desconto?.data_final_desconto ?? "")}">

                <div class="AcoesFormulario">

                    <button type="submit" class="BotaoPrincipal">
                        ${Editando ? "SALVAR ALTERAÇÕES" : "CADASTRAR"}
                    </button>

                    <button
                        type="button"
                        class="BotaoCancelar"
                        onclick="CarregarDescontosAdministrador()">
                        CANCELAR
                    </button>

                </div>

            </form>

        </div>
    `;
}


// SALVAR DESCONTO
async function SalvarDescontoAdministrador(event, id = null) {

    event.preventDefault();

    const formulario = document.getElementById(
        "FormularioDescontoAdministrador"
    );

    const dados = new URLSearchParams(
        new FormData(formulario)
    );

    const Editando = id !== null;

    try {

        const resposta = await fetch(
            Editando
                ? `/api/Administrador/Descontos/${id}`
                : "/api/Administrador/Descontos",
            {
                method: Editando ? "PUT" : "POST",
                credentials: "same-origin",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
                body: dados
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        alert(
            Editando
                ? "Desconto atualizado com sucesso!"
                : "Desconto cadastrado com sucesso!"
        );

        await CarregarDescontosAdministrador();

    } catch (erro) {

        console.error("Erro ao salvar desconto:", erro);

        alert(
            "Não foi possível salvar o desconto. Verifique os dados informados."
        );
    }
}


// EDITAR DESCONTO
function EditarDescontoAdministrador(id) {

    const desconto = DescontosAdministrador.find(
        item => Number(item.id_desconto_pk) === Number(id)
    );

    if (!desconto) {
        alert("Desconto não encontrado.");
        return;
    }

    ExibirFormularioDesconto(desconto);
}


// EXCLUIR DESCONTO
async function ExcluirDescontoAdministrador(id) {

    const confirmar = confirm(
        "Tem certeza de que deseja excluir este desconto?"
    );

    if (!confirmar) return;

    try {

        const resposta = await fetch(
            `/api/Administrador/Descontos/${id}`,
            {
                method: "DELETE",
                credentials: "same-origin"
            }
        );

        if (resposta.status === 401) {
            window.location.replace("/");
            return;
        }

        if (!resposta.ok) {
            throw new Error(await resposta.text());
        }

        alert("Desconto excluído com sucesso!");

        await CarregarDescontosAdministrador();

    } catch (erro) {

        console.error("Erro ao excluir desconto:", erro);

        alert(
            "Não foi possível excluir este desconto. Verifique se ele está associado a algum veículo."
        );
    }
}


// ======================================================
// SESSÃO ADMINISTRATIVA
// ======================================================


// VERIFICAR SESSÃO
async function VerificarAcessoAdministrador() {

    try {

        const resposta = await fetch(
            "/api/VerificaSessaoAdministrador",
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (!resposta.ok) {
            window.location.replace("/");
            return false;
        }

        const sessao = await resposta.json();

        if (sessao.logado !== true) {
            window.location.replace("/");
            return false;
        }

        document.getElementById("NomeAdministrador").innerText =
            sessao.nome || "Administrador";

        return true;

    } catch (erro) {

        console.error(
            "Erro ao verificar sessão administrativa:",
            erro
        );

        window.location.replace("/");

        return false;
    }
}


// SAIR DO PAINEL
async function SairPainelAdministrador() {

    try {

        const resposta = await fetch(
            "/api/SairAdministrador",
            {
                method: "POST",
                credentials: "same-origin"
            }
        );

        if (!resposta.ok) {
            alert("Não foi possível encerrar a sessão.");
            return;
        }

        window.location.replace("/");

    } catch (erro) {

        console.error("Erro ao sair do painel:", erro);

        alert("Erro ao conectar com o servidor.");
    }
}


// ======================================================
// INICIALIZAÇÃO
// ======================================================

document.addEventListener("DOMContentLoaded", async () => {

    const acessoPermitido = await VerificarAcessoAdministrador();

    if (!acessoPermitido) {
        return;
    }

    AbrirAreaAdministrador("carros");

});
