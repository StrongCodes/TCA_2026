// LÓGICA RECEBER RESPOSTA DO BACK DE PRINTAR OS ERROS NO FRONTEND:

async function VerificaInputLogin() {

    let inputEmailL = document.getElementById("InputTextoEmailLogin");
    let inputSenhaL = document.getElementById("InputTextoSenhaLogin");
    let inputCpfL = document.getElementById("InputTextoCpfLogin");

    let email = inputEmailL.value.trim();
    let senha = inputSenhaL.value;
    let cpf = inputCpfL.value.replace(/\D/g, "");

    let mensagem = document.getElementById("ParagrafoErroLogin");

    try {

        let Resultado = await ValidaLogin_Cliente(
            email,
            senha,
            cpf
        );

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








// LÓGICA DE ENVIAR AS CREDENCIAIS DO FRONT PARA DO BACKEND:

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







// LÓGICA DE MANIPULAR OS ELEMENTOS DO FRONTEND DE LOGIN:

function AbreLogin(){
    document.getElementById("DivFundo").style.display = "flex"
    document.getElementById("DivLogin").style.display = "flex";
    document.getElementById("DivFundo").style.backdropFilter = "blur(5px)";
    document.body.style.overflowY = "hidden";
}

function FechaLogin(){
    document.getElementById("DivFundo").style.display = "none"
    document.getElementById("DivLogin").style.display = "none";
    document.getElementById("DivFundo").style.backdropFilter = "none";
    document.body.style.overflowY = "auto";
}

if (document.getElementById("InputTextoNomeLogin")) {

    let sinalNome = 0;

    document.getElementById("InputTextoNomeLogin").addEventListener("focus", function() {

        document.getElementById("ParagrafoNome").style.animation =
            "AnimaçaoDoInputNomeClick 0.1s linear forwards";

        sinalNome = 1;
    });

    document.getElementById("InputTextoNomeLogin").addEventListener("blur", function() {

        if (sinalNome && document.getElementById("InputTextoNomeLogin").value.trim() === "") {
            document.getElementById("ParagrafoNome").style.animation =
                "AnimaçaoDoInputNomeSemClick 0.1s linear forwards";
        }

    });

    let sinalEmail = 0;

    document.getElementById("InputTextoEmailLogin").addEventListener("focus", function() {

        document.getElementById("ParagrafoEmail").style.animation =
            "AnimaçaoDoInputEmailClick 0.1s linear forwards";
        sinalEmail = 1;

    });

    document.getElementById("InputTextoEmailLogin").addEventListener("blur", function() {

        if (sinalEmail && document.getElementById("InputTextoEmailLogin").value.trim() === "") {
            document.getElementById("ParagrafoEmail").style.animation =
                "AnimaçaoDoInputEmailSemClick 0.1s linear forwards";
        }
    });

    let sinalSenha = 0;

    document.getElementById("InputTextoSenhaLogin").addEventListener("focus", function() {

        document.getElementById("ParagrafoSenha").style.animation =
            "AnimaçaoDoInputSenhaClick 0.1s linear forwards";

        sinalSenha = 1
    });

    document.getElementById("InputTextoSenhaLogin").addEventListener("blur", function() {

        if (sinalSenha && document.getElementById("InputTextoSenhaLogin").value.trim() === "") {
            document.getElementById("ParagrafoSenha").style.animation =
                "AnimaçaoDoInputSenhaSemClick 0.1s linear forwards";
        }

    });

    let sinalCpf = 0;

    document.getElementById("InputTextoCpfLogin").addEventListener("focus", function() {

        document.getElementById("ParagrafoCpf").style.animation =
            "AnimaçaoDoInputCpfClick 0.1s linear forwards";

        sinalCpf = 1;
    });

    document.getElementById("InputTextoCpfLogin").addEventListener("blur", function() {

        if (sinalCpf && document.getElementById("InputTextoCpfLogin").value.trim() === "") {
            document.getElementById("ParagrafoCpf").style.animation =
                "AnimaçaoDoInputCpfSemClick 0.1s linear forwards";
        }

    });

    let inputNome = document.getElementById("InputTextoNomeLogin");

    let placeholderNomeOriginal = inputNome.placeholder;

    inputNome.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "Seu nome completo";
        }, 50)

    });

    inputNome.addEventListener("blur", function(){

        this.placeholder = placeholderNomeOriginal;

    });

    let input = document.getElementById("InputTextoEmailLogin");

    let placeholderOriginal = input.placeholder;

    input.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "seu@email.com";
        }, 50)
    });


    input.addEventListener("blur", function(){
        this.placeholder = placeholderOriginal;
    });



    let inputSenha = document.getElementById("InputTextoSenhaLogin");

    let placeholderSenhaOriginal = inputSenha.placeholder;


    inputSenha.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "Sua senha";
        }, 50)

    });

    inputSenha.addEventListener("blur", function(){

        this.placeholder = placeholderSenhaOriginal;

    });

    let inputCpf = document.getElementById("InputTextoCpfLogin");

    let placeholderCpfOriginal = inputCpf.placeholder;

    inputCpf.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "000.000.000-00";
        }, 50)

    });

    inputCpf.addEventListener("blur", function(){

        this.placeholder = placeholderCpfOriginal;

    });
}

async function AtualizaUsuarioCabecario() {

    const iconeUsuario = document.getElementById("DivUsuario");
    const nomeUsuario = document.getElementById("ParagrafoNomeUsuario");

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

            // Usuário logado: ícone sem clique
            iconeUsuario.onclick = null;
            iconeUsuario.style.cursor = "default";

        } else {

            nomeUsuario.innerText = "";
            nomeUsuario.style.display = "none";

            // Usuário deslogado: ícone abre o login
            iconeUsuario.onclick = AbreLogin;
            iconeUsuario.style.cursor = "pointer";

        }

    } catch (erro) {

        console.error("Erro ao atualizar usuário:", erro);

        nomeUsuario.style.display = "none";
        iconeUsuario.onclick = AbreLogin;
        iconeUsuario.style.cursor = "pointer";

    }
}

document.addEventListener("DOMContentLoaded", () => {
    AtualizaUsuarioCabecario();
});