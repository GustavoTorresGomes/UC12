import java.util.ArrayList;
import java.util.Scanner;

public class Ativ10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> produtos = new ArrayList<>();
        ArrayList<Float> precos = new ArrayList<>();
        boolean valida = false;

        System.out.println("Sistema de Cadastro Inteligente de Produtos");
    
    do {
        System.out.print("Novo produto: ");
        produtos.add(scanner.next());
        System.out.print("Novo preço: ");
        precos.add(scanner.nextFloat());
        System.out.print("Deseja realizar novo cadastro? s/n");
        String op = scanner.next();
        if (op == "s") {
            valida = true;
        }

    } while (!valida);

    
}
}