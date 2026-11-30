import java.util.Scanner;

public class MenuDoWhile {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            // O menu é exibido pelo menos uma vez: o do-while testa a condição só no fim
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Continuar");
            System.out.println("2 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // consome a quebra de linha que sobrou após o número

            if (opcao == 1) {
                System.out.print("Digite uma palavra ou frase: ");
                String texto = scanner.nextLine();
                System.out.println("Você digitou: " + texto);
            } else if (opcao == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado.");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 2); // repete enquanto o usuário NÃO escolher sair

        scanner.close();
    }
}
