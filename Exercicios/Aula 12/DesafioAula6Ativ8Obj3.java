public class DesafioAula6Ativ8Obj3 {
    public static void main(String[] args) {
        int[] pedidos = {450, 1200, 850, 2000, 650, 1500};
        int valorMinimo = 1000;

        System.out.println("Pedidos elegíveis para frete gratuito:");

        for (int i = 0; i < pedidos.length; i++) {
            int valorAtual = pedidos[i];

            if (valorAtual > valorMinimo) {
                System.out.println("Pedido " + (i + 1) + " -> R$ " + valorAtual);
            }
        }
    }
}
