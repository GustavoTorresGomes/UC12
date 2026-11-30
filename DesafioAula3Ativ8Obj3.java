import java.util.Scanner;

public class DesafioAula3Ativ8Obj3 {
    public static void main(String[] args) {
    
    Scanner scanner = new Scanner(System.in);

    System.out.println("Cliente ativo? \n1 - Sim\n2 - Não");
    int cAtivo = scanner.nextInt();

    System.out.println("Valor da compra:");
    int vCompra = scanner.nextInt();

    if (cAtivo == 1) {
        if (vCompra >= 1000) {
            System.out.println("Cliente ativo com compra acima de R$1000,00. \nDesconto aplicado!");
        } else {
            System.out.println("Cliente ativo com compra abaixo de R$1000,00. \nDesconto não aplicado!");
        }
    } else if (cAtivo == 2) {
        System.out.println("Cliente inativo. \nSem desconto aplicado.");
    } else {
        System.out.println("Opção inválida.");
    }
    
    scanner.close();

    }
    
}

