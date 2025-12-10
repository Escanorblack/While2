
import java.util.Scanner;

public class at1 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Digite um número inteiro positivo: ");
        while (ler.hasNextInt()) {
            ler.next(); 
            System.out.print("Entrada inválida. Digite um número inteiro positivo: ");
        }
        int n = ler.nextInt();

        while (n < 0) {
            System.out.print("Número inválido. Digite um inteiro não-negativo: ");
            while (ler.hasNextInt()) {
                ler.next();
                System.out.print("Entrada inválida. Digite um inteiro não-negativo: ");
            }
            n = ler.nextInt();
        }

        int i = 0;
        while (i <= n) {
            System.out.println(i);
            i++;
        }

        ler.close();
    }
}
