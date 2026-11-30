import java.util.Scanner;

public class DesafioAula3Ativ8Obj2 {
    public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in);

    System.out.println("Quantidade em estoque: ");
    int estoque = scanner.nextInt();

    if (estoque < 0) {
        System.out.println("Erro: Quantidade em estoque não pode ser negativa.");
    } else if (estoque == 0) {
        System.out.println("Estoque esgotado.");
    } else if (estoque <= 10) {
        System.out.println("Estoque baixo. \nQuantidade em estoque: " + estoque);
    } else {
        System.out.println("Estoque suficiente. \nQuantidade em estoque: " + estoque);
    }

    scanner.close();

    }
    
}