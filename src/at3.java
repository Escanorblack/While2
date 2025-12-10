// ...existing code...
import java.util.Scanner;

public class at3 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int soma = 0;

        System.out.print("Digite um número (0 para sair): ");
        while (ler.hasNextInt()) {
            ler.next();
            System.out.print("Entrada inválida. Digite um número (0 para sair): ");
        }
        int n = ler.nextInt();

        while (n != 0) {
            soma += n;
            System.out.print("Digite um número (0 para sair): ");
            while (ler.hasNextInt()) {
                ler.next();
                System.out.print("Entrada inválida. Digite um número (0 para sair): ");
            }
            n = ler.nextInt();
        }

        System.out.println("Soma total: " + soma);
        ler.close();
    }
}
