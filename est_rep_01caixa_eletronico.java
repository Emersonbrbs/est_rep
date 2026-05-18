import static java.lang.IO.*;

void main() {
    IO.println("Digite sua senha: ");
    int tent = 1;

    while (tent < 4) {
        IO.println("Tentativa:" + tent);
        String senha = readln();


        if (senha.equals("4321")){
            IO.println("Senha Válida!");
            return;
        } else{
            IO.println("Senha Incorreta.");
        }
        tent++;
    }

    IO.println("Conta Bloqueada");
}