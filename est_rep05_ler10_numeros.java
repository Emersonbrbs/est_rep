import static java.lang.IO.*;

void main() {

    int numero;
    int soma = 0;
    int maior = Integer.MIN_VALUE; // o MAIOR valor ja vem vomo se fosse o menor valor possivel, ent qualquer primeiro numero digitado sera atribuido a variavel "maior"
    int menor = Integer.MAX_VALUE; // situação contraria da de cima
    int somaPares = 0;
    int somaImpares = 0;
    int qtdPares = 0;
    int qtdImpares = 0;

    // Ler 10 números
    for (int i = 1; i <= 10; i++) {

        print("Digite o " + i + "º número: ");

        numero = Integer.parseInt(readln());

        // Soma total
        soma += numero;

        // Maior número
        if (numero > maior) {
            maior = numero;
        }

        // Menor número
        if (numero < menor) {
            menor = numero;
        }

        // Verifica se é par ou ímpar
        if (numero % 2 == 0) {
            somaPares += numero;
            qtdPares++;
        } else {
            somaImpares += numero;
            qtdImpares++;
        }
    }

    // Média
    double media = (double) soma / 10;

    // Exibir resultados
    println("\n=== RESULTADOS ===");
    println("Soma dos números: " + soma);
    println("Média dos números: " + media);
    println("Maior número: " + maior);
    println("Menor número: " + menor);
    println("Soma dos números pares: " + somaPares);
    println("Soma dos números ímpares: " + somaImpares);
    println("Quantidade de pares: " + qtdPares);
    println("Quantidade de ímpares: " + qtdImpares);
}