import java.util.Scanner;

public class DesafioAula3Ativ8Obj1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro valor: ");
        int valor1 = scanner.nextInt();
        
        System.out.println("Digite o segundo valor: ");
        int valor2 = scanner.nextInt();
    
        System.out.println("Escolha a opção desejada: \n1 - Soma \n2 - Subtração \n3 - Multiplicação \n4 - Divisão");

        int opcao = scanner.nextInt();

        if (opcao == 1) {
            int resultado = valor1 + valor2;
            System.out.println("O resultado da soma é: " + resultado);
        } else if (opcao == 2) {
            int resultado = valor1 - valor2;
            System.out.println("O resultado da subtração é: " + resultado);
        } else if (opcao == 3) {
            int resultado = valor1 * valor2;
            System.out.println("O resultado da multiplicação é: " + resultado);
        } else if (opcao == 4) {
            if (valor2 != 0) {
                double resultado = (double) valor1 / valor2;
                System.out.println("O resultado da divisão é: " + resultado);
            } else {
                System.out.println("Erro: Divisão por zero não é permitida.");
            }
        } else {
            System.out.println("Opção inválida.");
        }
        
        scanner.close();
        
    }
   
}