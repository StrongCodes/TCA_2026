
// ======================================================
// LOGIN ADMINISTRATIVO
// ======================================================

let ModoLoginAdministrador = false;


// ======================================================
// ALTERNAR ENTRE CLIENTE E ADMINISTRADOR
// ======================================================

function AlternarTipoLogin() {

    ModoLoginAdministrador = !ModoLoginAdministrador;


    const DivNome =
        document.getElementById("DivNome");

    const DivCpf =
        document.getElementById("DivCpf");

    const DivLogin =
        document.getElementById("DivLogin");

    const Titulo =
        document.getElementById("DivTituloLogin");

    const Recepçao =
        document.getElementById("ParagrafoRecepçao");

    const Cadastro =
        document.getElementById("ParagrafoNãoTenhoUmaConta");

    const Botao =
        document.getElementById("BotaoAlternarLogin");

    const Mensagem =
        document.getElementById("ParagrafoErroLogin");


    if (ModoLoginAdministrador) {

        // ATIVAR LAYOUT ADMINISTRATIVO

        DivLogin.classList.add("ModoAdministrador");

        DivNome.style.display = "none";

        DivCpf.style.display = "none";

        Cadastro.style.display = "none";


        Titulo.innerText = "ACESSO ADMINISTRATIVO";

        Recepçao.innerHTML =
            "Bem-vindo à área administrativa da <strong>Spartacus</strong>!";


        Botao.classList.add("Administrador");


    } else {

        // VOLTAR AO LAYOUT DE CLIENTE

        DivLogin.classList.remove("ModoAdministrador");

        DivNome.style.display = "";

        DivCpf.style.display = "";

        Cadastro.style.display = "";


        Titulo.innerText = "SPARTACUS ID";

        Recepçao.innerHTML = `
            Bem-vindo à sua área, <strong>Spartacus</strong>!<br><br>
            • <strong>Avaliar</strong> veículos<br>
            • <strong>Comprar</strong> veículos<br>
            • <strong>Locar</strong> veículos
        `;


        Botao.classList.remove("Administrador");

    }


    // LIMPAR MENSAGEM

    Mensagem.innerText = "";

    Mensagem.style.display = "none";


    // LIMPAR CAMPOS AO ALTERNAR

    document.getElementById("InputTextoEmailLogin").value = "";

    document.getElementById("InputTextoSenhaLogin").value = "";

    document.getElementById("InputTextoCpfLogin").value = "";

    document.getElementById("InputTextoNomeLogin").value = "";


    // ATUALIZAR RÓTULOS

    document.querySelectorAll(
        "#DivInputs p"
    ).forEach(rotulo => {

        rotulo.classList.remove("RotuloElevado");

    });

}



// ======================================================
// DIRECIONAR PARA O LOGIN CORRETO
// ======================================================

function VerificaLoginSelecionado() {

    if (ModoLoginAdministrador) {

        VerificaInputLoginAdministrador();

    } else {

        VerificaInputLogin();

    }

}



// ======================================================
// VALIDAR LOGIN ADMINISTRATIVO
// ======================================================

async function VerificaInputLoginAdministrador() {

    const Email =
        document.getElementById("InputTextoEmailLogin").value.trim();

    const Senha =
        document.getElementById("InputTextoSenhaLogin").value;

    const Mensagem =
        document.getElementById("ParagrafoErroLogin");


    if (Email === "" || Senha === "") {

        Mensagem.innerText = "Preencha todos os campos!";

        Mensagem.style.color = "red";

        Mensagem.style.display = "block";

        return;
    }


    try {

        const Resultado = await ValidaLogin_Administrador(
            Email,
            Senha
        );


        if (Resultado > 0) {

            Mensagem.innerText =
                "Acesso administrativo autorizado!";

            Mensagem.style.color = "green";

            Mensagem.style.display = "block";


            setTimeout(() => {

                window.location.href =
                    "/TELAS/TelaAdministrador.html";

            }, 800);


        } else {

            const mensagens = {

                0: "E-mail ou senha incorretos!",

                "-1": "Erro ao acessar o banco de dados!"

            };


            Mensagem.innerText =
                mensagens[Resultado] ||
                "Não foi possível realizar o login.";

            Mensagem.style.color = "red";

            Mensagem.style.display = "block";

        }


    } catch (erro) {

        console.error(
            "Erro no login administrativo:",
            erro
        );

        Mensagem.innerText =
            "Erro ao conectar com o servidor!";

        Mensagem.style.color = "red";

        Mensagem.style.display = "block";

    }

}



// ======================================================
// REQUISIÇÃO AO BACKEND
// ======================================================

async function ValidaLogin_Administrador(Email, Senha) {

    const dados = new URLSearchParams();

    dados.append("Email", Email);

    dados.append("Senha", Senha);


    const resposta = await fetch(
        "/api/ValidaLogin_Administrador",
        {
            method: "POST",

            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },

            body: dados.toString()
        }
    );


    const Resultado = await resposta.text();

    return Number(Resultado);

}
