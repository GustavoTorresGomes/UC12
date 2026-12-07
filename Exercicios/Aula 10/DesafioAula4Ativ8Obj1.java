import java.util.Scanner;

public class DesafioAula4Ativ8Obj1 {
    public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in);

    System.out.println("Quantos anos você tem?");
    int idade = scanner.nextInt();

    if (idade >= 18) {
        System.out.println("Você é maior de idade.");
    } else if (idade < 18){
        System.out.println("Você é menor de idade.");
    } else {
        System.out.println("Idade inválida. Tente novamente!");
    }

    scanner.close();

    }
}
