import java.util.Scanner;

public class DesafioAula4Ativ8Obj3 {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);

    System.out.println("Quantas compras este cliente fez?");
    int cliente = scanner.nextInt();

    if (cliente <= 5) {
        System.out.println("Este cliente é nível BRONZE.");
    } else if (cliente >= 6 && cliente <= 10) {
        System.out.println("Este cliente é nível PRATA.");
    } else if (cliente >= 11 && cliente <= 15) {
        System.out.println("Este cliente é nível OURO.");
    } else if (cliente >= 16) {
        System.out.println("Este cliente é nível PREMIUM.");
    } else {
        System.out.println("Resposta inválida. Tente novamente!");
    }
    }
}
