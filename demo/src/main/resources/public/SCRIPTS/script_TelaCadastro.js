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