// LÓGICA RECEBER RESPOSTA DO BACK DE PRINTAR OS ERROS NO FRONTEND:

async function VerificaInputCadastro() {

    let inputNomeC = document.getElementById("InputTextoNomeCadastro");
    let inputEmailC = document.getElementById("InputTextoEmailCadastro");
    let inputSenhaC = document.getElementById("InputTextoSenhaCadastro");
    let inputCpfC = document.getElementById("InputTextoCpfCadastro");

    let Nome = inputNomeC.value.trim();
    let Email = inputEmailC.value.trim();
    let Senha = inputSenhaC.value;
    let Cpf = inputCpfC.value.replace(/\D/g, "");

    let mensagem = document.getElementById("ParagrafoErroCadastro");

    try {

        let Resultado = await ValidaCadastro_Cliente(
            Nome,
            Senha,
            Email,
            Cpf
        );

        const mensagens = {
            "CADASTRO_REALIZADO": "Cadastro realizado com sucesso!",
            "CLIENTE_EXISTENTE": "Este e-mail ou CPF já está cadastrado!",
            "NOME_INVALIDO": "Informe um nome válido!",
            "SENHA_INVALIDA": "Informe uma senha válida!",
            "EMAIL_VAZIO": "Preencha o campo de e-mail!",
            "EMAIL_INVALIDO": "Digite um e-mail válido!",
            "CPF_VAZIO": "Preencha o campo de CPF!",
            "CPF_INVALIDO": "Digite um CPF válido com 11 números!",
            "ERRO_BANCO": "Erro ao consultar o banco de dados!"
        };

        mensagem.innerText =
            mensagens[Resultado] || "Não foi possível realizar o cadastro. Tente novamente.";

        mensagem.style.color =
            Resultado === "CADASTRO_REALIZADO" ? "green" : "red";

        mensagem.style.display = "block";

        if (Resultado === "CADASTRO_REALIZADO") {

            inputNomeC.value = "";
            inputEmailC.value = "";
            inputSenhaC.value = "";
            inputCpfC.value = "";

            setTimeout(() => {
                window.close();
            }, 1000);
        }

    } catch (erro) {

        console.error("Erro no cadastro:", erro);

        mensagem.innerText = "Erro de comunicação com o servidor!";
        mensagem.style.color = "red";
        mensagem.style.display = "block";
    }
}








// LÓGICA DE ENVIAR AS CREDENCIAIS DO FRONT PARA DO BACKEND:

async function ValidaCadastro_Cliente(Nome, Senha, Email, Cpf) {

    const dados = new URLSearchParams();

    dados.append("Nome", Nome);
    dados.append("Senha", Senha);
    dados.append("Email", Email);
    dados.append("Cpf", Cpf);

    const resposta = await fetch("/api/ValidaCadastro_Cliente", {
        method: "POST",
        headers: {
            "Content-Type": "application/x-www-form-urlencoded"
        },
        body: dados.toString()
    });

    const Resultado = await resposta.text();

    if (!resposta.ok) {
        throw new Error(
            `Erro HTTP ${resposta.status}: ${Resultado}`
        );
    }

    return Resultado;
}







// LÓGICA MANIPULAR ELEMENTOS DO FRONTEND DE CADASTRO:

if (document.getElementById("InputTextoNomeCadastro")) {
    let CadastroSinalNome = 0;

    document.getElementById("InputTextoNomeCadastro").addEventListener("focus", function() {

        document.getElementById("ParagrafoNome").style.animation =
            "AnimaçaoDoInputNomeClick 0.1s linear forwards";

        CadastroSinalNome = 1;
    });

    document.getElementById("InputTextoNomeCadastro").addEventListener("blur", function() {
        
        if (CadastroSinalNome && this.value.trim() === "") {
            document.getElementById("ParagrafoNome").style.animation =
                "AnimaçaoDoInputNomeSemClick 0.1s linear forwards";
        }
    
    });


    let CadastroSinalEmail = 0;

    document.getElementById("InputTextoEmailCadastro").addEventListener("focus", function() {

        document.getElementById("ParagrafoEmail").style.animation =
            "AnimaçaoDoInputEmailClick 0.1s linear forwards";
        CadastroSinalEmail = 1;

    });

    document.getElementById("InputTextoEmailCadastro").addEventListener("blur", function() {
    
        if (CadastroSinalEmail && this.value.trim() === "") {
            document.getElementById("ParagrafoEmail").style.animation =
                "AnimaçaoDoInputEmailSemClick 0.1s linear forwards";
        }
    
    });


    let CadastroSinalSenha = 0;

    document.getElementById("InputTextoSenhaCadastro").addEventListener("focus", function() {

        document.getElementById("ParagrafoSenha").style.animation =
            "AnimaçaoDoInputSenhaClick 0.1s linear forwards";

        CadastroSinalSenha = 1;
    });

    document.getElementById("InputTextoSenhaCadastro").addEventListener("blur", function() {
        
        if (CadastroSinalSenha && this.value.trim() === "") {
            document.getElementById("ParagrafoSenha").style.animation =
                "AnimaçaoDoInputSenhaSemClick 0.1s linear forwards";
        }
    
    });

    let CadastroSinalCpf = 0;

    document.getElementById("InputTextoCpfCadastro").addEventListener("focus", function() {

        document.getElementById("ParagrafoCpf").style.animation =
            "AnimaçaoDoInputCpfClick 0.1s linear forwards";

        CadastroSinalCpf = 1;
    });

    document.getElementById("InputTextoCpfCadastro").addEventListener("blur", function() {
        
        if (CadastroSinalCpf && this.value.trim() === "") {
            document.getElementById("ParagrafoCpf").style.animation =
                "AnimaçaoDoInputCpfSemClick 0.1s linear forwards";
        }
    
    });

    let CadastroInputNome = document.getElementById("InputTextoNomeCadastro");

    let CadastroPlaceholderNomeOriginal = CadastroInputNome.placeholder;


    CadastroInputNome.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "Seu nome completo";
        }, 50)

    });


    CadastroInputNome.addEventListener("blur", function(){

        this.placeholder = CadastroPlaceholderNomeOriginal;

    });


    let CadastroInput = document.getElementById("InputTextoEmailCadastro");

    let CadastroPlaceholderOriginal = CadastroInput.placeholder;

    CadastroInput.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "seu@email.com";
        }, 50)
    });


    CadastroInput.addEventListener("blur", function(){
        this.placeholder = CadastroPlaceholderOriginal;
    });


    let CadastroInputSenha = document.getElementById("InputTextoSenhaCadastro");

    let CadastroPlaceholderSenhaOriginal = CadastroInputSenha.placeholder;


    CadastroInputSenha.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "Sua senha";
        }, 50)

    });


    CadastroInputSenha.addEventListener("blur", function(){

        this.placeholder = CadastroPlaceholderSenhaOriginal;

    });


    let CadastroInputCpf = document.getElementById("InputTextoCpfCadastro");

    let CadastroPlaceholderCpfOriginal = CadastroInputCpf.placeholder;


    CadastroInputCpf.addEventListener("focus", function(){

        setTimeout(() =>{
            this.placeholder = "000.000.000-00";
        }, 50)

    });


    CadastroInputCpf.addEventListener("blur", function(){

        this.placeholder = CadastroPlaceholderCpfOriginal;

    });
}