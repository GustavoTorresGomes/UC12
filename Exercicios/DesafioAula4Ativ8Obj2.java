import java.util.Scanner;

public class DesafioAula4Ativ8Obj2 {
    public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in);

    int p1 = 1;
    int p2 = 2;
    int p3 = 3;

    int banana = 7;
    int laranja = 5;
    int abacaxi = 3;
    
    System.out.println("Escolha o produto desejado:\n1 - Banana\n2 - Laranja\n3 - Abacaxi");
    int estoque = scanner.nextInt();

    if (estoque == p1) {
        System.out.println("Tem " + banana + " bananas em estoque.");
    } else if (estoque == p2) {
        System.out.println("Tem " + laranja + " laranjas em estoque.");
    } else if (estoque == p3) {
        System.out.println("Tem " + abacaxi + " abacaxis em estoque.");
    } else {
        System.out.println("Produto inválido. Tente novamente!");
    }
    }
}