// LÓGICA DE MANIPULAR OS ELEMENTOS DO FRONTEND DE CONTATO:

let div = document.getElementById("DivContato");
let timeoutContato;

div.addEventListener("mouseenter", () => {

    clearTimeout(timeoutContato);

    div.style.animation = "AnimaçaoContato 0.5s linear forwards";

    timeoutContato = setTimeout(() => {
        document.getElementById("ParagrafoContato").style.display = "flex";
    }, 300);

    document.getElementById("DivLogoWhatsApp").style.right = "-2%";
    document.getElementById("DivLogoWhatsApp").style.transform = "scale(1.40)";
});


div.addEventListener("mouseleave", () => {

    clearTimeout(timeoutContato);

    div.style.animation = "AnimaçaoContatoDois 0.5s linear forwards";

    document.getElementById("ParagrafoContato").style.display = "none";

    document.getElementById("DivLogoWhatsApp").style.right = "-12.5%";
    document.getElementById("DivLogoWhatsApp").style.transform = "none";
});