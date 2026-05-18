import static java.lang.IO.*;

void main() {

    int voto;
    int votosJoao = 0;
    int votosMaria = 0;
    int votosNulos = 0;

    // Ler 10 votos
    for (int i = 1; i <= 10; i++) {

        print("Digite o voto " + i + ": ");
        voto = Integer.parseInt(readln());

        // Verificar candidato
        if (voto == 1) {
            votosJoao++;
        } else if (voto == 2) {
            votosMaria++;
        } else {
            votosNulos++;
        }
    }

    // Exibir resultado
    println("\n=== RESULTADO DA ELEIÇÃO ===");
    println("João: " + votosJoao + " voto(s)");
    println("Maria: " + votosMaria + " voto(s)");
    println("Nulos: " + votosNulos + " voto(s)");
}