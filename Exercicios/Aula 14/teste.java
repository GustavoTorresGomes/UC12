import java.util.ArrayList;
import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = new String[5];

        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Digite o nome da " + (i + 1) + "ª pessoa: ");
            nomes[i] = scanner.nextLine();
        }

        ArrayList<String> listaNomes = new ArrayList<>();
        for (String nome : nomes) {
            listaNomes.add(nome);
        }

        System.out.println("\n--- Nomes cadastrados ---");
        for (String nome : listaNomes) {
            System.out.println(nome);
        }

        scanner.close();

    }
}
