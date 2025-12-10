import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Quantos números da sequência de Fibonacci deseja exibir? ");
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Entrada inválida. Digite um número inteiro: ");
        }
        int n = sc.nextInt();
        
        int a = 0, b = 1;
        int i = 0;
        
        System.out.println("Sequência de Fibonacci:");
        while (i < n) {
            System.out.println(a);
            int temp = a + b;
            a = b;
            b = temp;
            i++;
        }
        
        sc.close();
    }
}