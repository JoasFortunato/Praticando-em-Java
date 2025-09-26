import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in); 

    System.out.println("Digite um valor");
    int A = scanner.nextInt();

    System.out.println("Digite um valor");
    int B = scanner.nextInt();

    System.out.println("Digite um valor");
    int C = scanner.nextInt();

    System.out.println("Digite um valor");
    int D = scanner.nextInt();

    System.out.println("Digite um valor");
    int E = scanner.nextInt();
    
    // encontra o maior valor
    int maior = (A);
    if (B > maior) maior = B;
    if (C > maior) maior = C;
    if (D > maior) maior = D;
    if (E > maior) maior = E;

    System.out.println("Maior venda foi: " + maior);

    scanner.close();
}
}
