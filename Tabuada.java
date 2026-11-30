import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = scanner.nextInt();

        System.out.println("\nTabuada do " + numero + ":");

        int i = 1;                       // 1) inicializa o contador
        while (i <= 10) {                // 2) testa a condição ANTES de cada volta
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;                         // 3) atualiza o contador (senão vira laço infinito)
        }

        scanner.close();
    }
}
