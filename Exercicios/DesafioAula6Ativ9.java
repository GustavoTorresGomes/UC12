public class DesafioAula6Ativ9 {
    public static void main(String[] args) {
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam", "Notebook"};
        int[] estoques = {15, 8, 12, 4, 20, 7};

        int estoqueMinimo = 10;
        int totalAprovados = 0;

        System.out.println("Produtos prontos para a campanha promocional:");

        for (int i = 0; i < produtos.length; i++) {

            if (estoques[i] >= estoqueMinimo) {
                System.out.println(produtos[i] + " -> " + estoques[i] + " unidades");
                totalAprovados++; 
            }
        }

        System.out.println("Total de produtos aprovados: " + totalAprovados);
    }
}
