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