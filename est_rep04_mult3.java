import static java.lang.IO.*;

void main() {

    int numero = 1;
    int soma = 0;

    while (numero <= 100) {

        if (numero % 3 == 0) {
            soma = soma + numero;
        }

        numero++;
    }

    IO.println("A soma dos múltiplos de 3 entre 1 e 100 é: " + soma);
}