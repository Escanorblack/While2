import java.util.Scanner;

public class at5 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        while (ler.hasNextInt()) {
            ler.next();
            System.out.print("Entrada inválida. Digite um número inteiro: ");
        }
        int numero = ler.nextInt();

        System.out.println("\nTabuada do " + numero + ":");
        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }

        ler.close();
    }
}