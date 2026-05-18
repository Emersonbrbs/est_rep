import static java.lang.IO.*;

void main() {
    int cont = 1;
    double soma = 0;
    float valor = 1;


    while (valor != 0) {

        IO.println("Valor do produto " + cont + ":");
        IO.print("R$ ");
        valor = Float.parseFloat(readln());
        cont++;
        soma = soma + valor;

    }
    IO.println("A soma total é: R$5" + soma);


}