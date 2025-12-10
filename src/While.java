import java.util.Scanner;

public class While {
    public static void main(String[] args) { 
        int idades;
        int contador = 0;
        Scanner ler = new Scanner(System.in);
        System.out.print("Digite uma idade: ");
            idades = ler.nextInt();
        while (idades >= 0) { 
            contador++;
            System.out.print("Digite uma idade: ");
            idades = ler.nextInt();
        }
        System.out.println("Foram informadas "+contador+" válidas!");
        System.out.println("FIM DO PROGRAMA!");
        ler.close();
    }
}