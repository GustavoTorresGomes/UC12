import java.util.Scanner;

public class Ativ9Obj2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String[] nomes = new String[5];
        int[] quantidades = new int[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Produto: ");
            nomes[i] = scanner.next();

            System.out.print("Quantidade: ");
            double qtd = scanner.nextDouble();
            quantidades[i] = (int) qtd;
        }

        for (int i = 0; i < 5; i++) {
            System.out.println(nomes[i] + " - " + quantidades[i]);
        }
    }
    
}
