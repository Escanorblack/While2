import java.util.Scanner;

public class at6 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double total = 0;

        System.out.print("Digite o valor do produto (0 para finalizar): ");
        while (ler.hasNextDouble()) {
            ler.next();
            System.out.print("Entrada inválida. Digite o valor do produto (0 para finalizar): ");
        }
        double valor = ler.nextDouble();

        while (valor > 0) {
            total += valor;
            System.out.print("Digite o valor do produto (0 para finalizar): ");
            while (ler.hasNextDouble()) {
                ler.next();
                System.out.print("Entrada inválida. Digite o valor do produto (0 para finalizar): ");
            }
            valor = ler.nextDouble();
        }

        System.out.println("\nTotal da compra: R$ " + String.format("%.2f", total));
        ler.close();
    }
}