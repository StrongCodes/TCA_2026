
// LÓGICA RECEBER RESPOSTA DO BACK E MOSTRAR OS ERROS NO FRONTEND

async function VerificaInputLogin() {

    let inputEmailL = document.getElementById("InputTextoEmailLogin");
    let inputSenhaL = document.getElementById("InputTextoSenhaLogin");
    let inputCpfL = document.getElementById("InputTextoCpfLogin");

    let email = inputEmailL.value.trim();
    let senha = inputSenhaL.value;
    let cpf = inputCpfL.value.replace(/\D/g, "");

    let mensagem = document.getElementById("ParagrafoErroLogin");

    try {

        let Resultado = await ValidaLogin_Cliente(email, senha, cpf);

        if (Resultado > 0) {

            mensagem.innerText = "Login bem sucedido!";
            mensagem.style.color = "green";
            mensagem.style.display = "block";

            await AtualizaUsuarioCabecario();

            setTimeout(() => {

                let TelaDesejada = sessionStorage.getItem("TelaAposLogin");

                if (TelaDesejada) {

                    sessionStorage.removeItem("TelaAposLogin");

                    MudaTela(
                        TelaDesejada,
                        sessionStorage.getItem("IDdetalhes")
                    );

                } else {

                    document.getElementById("DivFechaLogin").click();

                }

            }, 1000);

        } else {

            const mensagens = {
                0: "E-mail, CPF ou senha incorretos!",
                "-1": "Erro ao acessar o banco de dados!",
                "-2": "Verifique os dados informados!"
            };

            mensagem.innerText =
                mensagens[Resultado] || "Não foi possível realizar o login.";

            mensagem.style.color = "red";
            mensagem.style.display = "block";
        }

    } catch (erro) {

        console.error("Erro no login:", erro);

        mensagem.innerText = "Erro ao conectar com o servidor!";
        mensagem.style.color = "red";
        mensagem.style.display = "block";
    }
}


// ENVIAR CREDENCIAIS DO CLIENTE

async function ValidaLogin_Cliente(Email, Senha, Cpf) {

    const dados = new URLSearchParams();

    dados.append("Email", Email);
    dados.append("Senha", Senha);
    dados.append("Cpf", Cpf);

    const resposta = await fetch("/api/ValidaLogin_Cliente", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: dados.toString()
    });

    const Resultado = await resposta.text();

    return Number(Resultado);
}


// ABRIR LOGIN

function AbreLogin() {

    document.getElementById("DivFundo").style.display = "flex";
    document.getElementById("DivLogin").style.display = "flex";

    document.getElementById("DivFundo").style.backdropFilter = "blur(5px)";

    document.body.style.overflowY = "hidden";
}


// FECHAR LOGIN

function FechaLogin() {

    document.getElementById("DivFundo").style.display = "none";
    document.getElementById("DivLogin").style.display = "none";

    document.getElementById("DivFundo").style.backdropFilter = "none";

    document.body.style.overflowY = "auto";
}


// ABRIR MINHA GARAGEM

function AbrirMinhaGaragem() {

    window.location.href = "/TELAS/TelaMinhaGaragem.html";

}


// ATUALIZAR USUÁRIO NO CABEÇALHO

async function AtualizaUsuarioCabecario() {

    const iconeUsuario =
        document.getElementById("DivUsuario");

    const nomeUsuario =
        document.getElementById("ParagrafoNomeUsuario");

    if (!iconeUsuario || !nomeUsuario) return;

    try {

        const resposta = await fetch("/api/VerificaSessao");

        if (!resposta.ok) {
            throw new Error("Erro ao verificar usuário");
        }

        const dados = await resposta.json();

        if (dados.logado) {

            nomeUsuario.innerText = dados.nome;
            nomeUsuario.style.display = "flex";

            iconeUsuario.onclick = AbrirMinhaGaragem;
            nomeUsuario.onclick = AbrirMinhaGaragem;

            iconeUsuario.style.cursor = "pointer";
            nomeUsuario.style.cursor = "pointer";

        } else {

            nomeUsuario.innerText = "";
            nomeUsuario.style.display = "none";

            iconeUsuario.onclick = AbreLogin;
            nomeUsuario.onclick = null;

            iconeUsuario.style.cursor = "pointer";

        }

    } catch (erro) {

        console.error("Erro ao atualizar usuário:", erro);

        nomeUsuario.innerText = "";
        nomeUsuario.style.display = "none";

        iconeUsuario.onclick = AbreLogin;
        nomeUsuario.onclick = null;

        iconeUsuario.style.cursor = "pointer";

    }

}


// ATUALIZAR USUÁRIO QUANDO A PÁGINA ABRIR

document.addEventListener("DOMContentLoaded", () => {

    AtualizaUsuarioCabecario();

});


// ======================================================
// LÓGICA DOS CAMPOS DE LOGIN
// ======================================================

document.addEventListener("DOMContentLoaded", () => {

    const camposLogin = [

        {
            input: "InputTextoNomeLogin",
            rotulo: "ParagrafoNome",
            placeholder: "Seu nome completo"
        },

        {
            input: "InputTextoEmailLogin",
            rotulo: "ParagrafoEmail",
            placeholder: "seu@email.com"
        },

        {
            input: "InputTextoSenhaLogin",
            rotulo: "ParagrafoSenha",
            placeholder: "Sua senha"
        },

        {
            input: "InputTextoCpfLogin",
            rotulo: "ParagrafoCpf",
            placeholder: "000.000.000-00"
        }

    ];

    camposLogin.forEach(campo => {

        const input = document.getElementById(campo.input);
        const rotulo = document.getElementById(campo.rotulo);

        if (!input || !rotulo) return;

        const placeholderOriginal = input.placeholder;

        // ATUALIZAR POSIÇÃO DO RÓTULO

        function AtualizaRotulo() {

            if (
                input.value.trim() !== "" ||
                document.activeElement === input
            ) {

                rotulo.classList.add("RotuloElevado");

            } else {

                rotulo.classList.remove("RotuloElevado");

            }

        }


        // QUANDO CLICAR NO INPUT

        input.addEventListener("focus", () => {

            rotulo.classList.add("RotuloElevado");

            input.placeholder = campo.placeholder;

        });


        // QUANDO SAIR DO INPUT

        input.addEventListener("blur", () => {

            AtualizaRotulo();

            input.placeholder = placeholderOriginal;

        });


        // QUANDO DIGITAR

        input.addEventListener("input", () => {

            AtualizaRotulo();

        });


        // VERIFICAR SE JÁ EXISTE TEXTO NO CAMPO

        AtualizaRotulo();

    });

});
