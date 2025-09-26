import java.util.Scanner;

 public class Exercicio4 {
    public static void main(String[] args) {
   
      Scanner scanner = new Scanner(System.in);
      System.out.println("Digite sua primeira nota:");
      double nota1 = scanner.nextDouble();

      System.out.println("Digite sua segunda nota:");
      double nota2 = scanner.nextDouble();

      System.out.println("Digite sua terceira nota:");
      double nota3 = scanner.nextDouble();

   
      // media

      double media = (nota1 + nota2 + nota3) / 3;


      if (media >= 7) {
         System.out.printf("Você está aprovado e sua média é: %.2f" , media);
      }
      else {
         System.out.printf("VOcê está reprovado e sua média é: %.2f", media);
      }
      scanner.close();
    }

 }
