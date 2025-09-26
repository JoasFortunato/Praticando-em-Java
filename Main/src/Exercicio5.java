import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número:");

        for (int i = 0; i <=50; i++) {
        if (i % 2 == 0) {
        System.out.println(i); // imprima apenas os numeros pares de 0 a 50
         }  
     }
      scanner.close();
    }
}
