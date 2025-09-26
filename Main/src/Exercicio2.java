import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
    Scanner Scanner = new Scanner(System.in);
    System.out.println("Digite o primeiro numero inteiro: ");
    int a = Scanner.nextInt();

    System.out.println("Digite o segundo numero inteiro: ");
    int b = Scanner.nextInt();

    System.out.println("Soma: " + (a + b));
    System.out.println("Subtração: " + (a - b));
    System.out.println("Multiplicação: " + (a * b));
    
    if (a == 0 || b ==0 ) {
        System.out.println("Não é possivel dividir por zero");
    }
    else {
    double divisao = (double) a / b;
    System.out.println("Divisao : " + divisao);
    }
    
    Scanner.close();
};
}
