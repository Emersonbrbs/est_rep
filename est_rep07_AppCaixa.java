import static java.lang.IO.*;

void main() {

    double saldo = 500.0;
    int opcao;
    double valor;

    do {

        println("\n=== CAIXA ELETRÔNICO ===");
        println("1 - Saque");
        println("2 - Depósito");
        println("3 - Saldo");
        println("0 - Sair");

        print("Escolha uma opção: ");
        opcao = Integer.parseInt(readln());

        switch (opcao) {

            case 1:
                print("Digite o valor do saque: ");
                valor = Double.parseDouble(readln());

                if (valor <= 0) {
                    println("Valor inválido!");
                } else if (valor > saldo) {
                    println("Saldo insuficiente!");
                } else {
                    saldo -= valor;
                    println("Saque realizado com sucesso!");
                }
                break;

            case 2:
                print("Digite o valor do depósito: ");
                valor = Double.parseDouble(readln());

                if (valor <= 0) {
                    println("Valor inválido!");
                } else {
                    saldo += valor;
                    println("Depósito realizado com sucesso!");
                }
                break;

            case 3:
                println("Saldo atual: R$ " + saldo);
                break;

            case 0:
                println("Encerrando o sistema...");
                break;

            default:
                println("Opção inválida!");
        }

    } while (opcao != 0);
}