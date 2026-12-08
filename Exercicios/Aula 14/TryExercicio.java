import java.util.Scanner;

public class TryExercicio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num = 0;
        System.out.print("Digite um número: ");
        
        try {
            num = scanner.nextInt();
        } catch (Exception e) {
            System.out.println("Ocorreu um erro!\nErro: " + e.getMessage());
        }

        System.out.println("Número digitado: " + num);
        scanner.close();

    }
}
