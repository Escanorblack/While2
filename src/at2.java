import java.util.Scanner;

public class at2 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        String senha;

        System.out.print("Digite a senha: ");
        senha = ler.nextLine();

        while (senha.equals("Java1234")) {
            System.out.println("Senha incorreta! Tente novamente.");
            System.out.print("Digite a senha: ");
            senha = ler.nextLine();
        }

        System.out.println("Senha correta.");
        ler.close();
    }
}