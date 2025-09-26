import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Digite seu nome");
    String nome = scanner.nextLine();

    System.out.println("Qual a sua idade?");
    int idade = scanner.nextInt();
    
    if (idade <18) { 
        System.out.println("Olá " + nome + ",você tem " + idade + " e não pode se matricular! ");
    } else {
        System.out.println("Olá " + nome + ",você tem " + idade + " e pode se matricular! ");
    }
 scanner.close();   
}
    
}