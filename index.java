let progresso = 0;

const barra = document.getElementById("bar");
const status = document.getElementById("status");

const mensagens = [
    "Analisando dispositivo...",
    "Verificando arquivos...",
    "Verificando conexões...",
    "Buscando possíveis vulnerabilidades...",
    "Finalizando..."
];

let indice = 0;

const intervalo = setInterval(()=>{

    progresso += 2;

    barra.style.width = progresso + "%";

    if(progresso % 20 == 0 && indice < mensagens.length){
        status.innerHTML = mensagens[indice];
        indice++;
    }

    if(progresso >= 100){

        clearInterval(intervalo);

        document.getElementById("loading").style.display="none";
        document.getElementById("resultado").classList.remove("hidden");

    }

},100);