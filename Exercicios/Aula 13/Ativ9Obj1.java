import java.util.ArrayList;
import java.util.Scanner;

public class Ativ9Obj1 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> produtos = new ArrayList<>();
        String nome;

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do produto " + (i + 1) + ": ");
            nome = scanner.nextLine();
            produtos.add(nome);
        }

        System.out.println("\nProdutos cadastrados: " + produtos);
        scanner.close();
    }
    
}
