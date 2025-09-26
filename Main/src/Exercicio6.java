import java.util.Scanner;

public class Exercicio6 {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o nome do Livro ");
        String livro = scanner.nextLine();

        System.out.println("Digite o nome do autor; ");
        String autor = scanner.nextLine();

        System.out.println("Digite o ano do livro:");
        int ano = scanner.nextInt();


    System.out.println("livro: "+ livro + "autor: "+ autor + "ano: "+  ano );
        scanner.close();
    }
}