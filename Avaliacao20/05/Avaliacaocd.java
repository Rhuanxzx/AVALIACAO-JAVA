/*Elabore um programa em Java 25 para gerir e analisar o consumo de água de uma residência durante um período de testes.
O programa deve funcionar da seguinte forma:
• Estrutura de Repetição e Atribuição: O programa deve solicitar ao utilizador que introduza o consumo diário de água
(em litros, valor real) de vários dias seguidos. A leitura deve ser interrompida imediatamente quando o utilizador
introduzir o valor 0.
• Processamento: Durante a leitura, o programa deve acumular o consumo total introduzido e contar quantos dias
válidos foram registados.
• Estrutura Condicional: Ao encerrar a repetição (quando for digitado 0), o programa deve calcular a média diária de
consumo (Consumo Total / Dias Registados) e exibir uma classificação com base nos seguintes critérios:
◦ Se a média for menor que 100 litros: "Consumo Sustentável"
◦ Se a média for entre 100 e 175 litros: "Consumo Moderado"
◦ Se a média for maior que 175 litros: "Consumo Excessivo"
Nota: Garanta que o programa exiba uma mensagem de aviso caso o utilizador digite 0 logo na primeira tentativa, evitando
divisões por zero. */

void main(){

    double consumo;
    double media;
    int dias = 0;
    double total = 0;

    consumo = Double.parseDouble(IO.readln("Digite o consumo de água em litros: "));
   
    while (consumo!=0) {
        total = total + consumo;

        dias++;

        consumo = Double.parseDouble(IO.readln("Digite o consumo de água em litros: "));

    }

    media = total/dias;
    IO.println("O consumo em média foi de:" + media);

    if (media<100){
        IO.println("Sua média de consumo é " + media + " é sustentável!!");
    }
    else if (media >= 100 && media<175){
        IO.println("Sua média de consumo é " + media + " é Moderado!!");
    }
    else if (media>175){
        IO.println("Sua média de consumo é " + media + " é Excessivo!!");
    }

    
}