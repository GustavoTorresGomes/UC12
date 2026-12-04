public class DesafioAula6Ativ10 {
    public static void main(String[] args) {
        String[] produtos = {"Mouse", "Teclado", "Monitor", "Headset", "Webcam", "Notebook"};
        int[] estoques = {15, 0, 12, 4, 20, 7};

        int totalSemEstoque = 0;
        int totalReposicaoUrgente = 0;
        int totalEstoqueCritico = 0;
        int totalEstoqueNormal = 0;

        for (int i = 0; i < produtos.length; i++) {
            int qtdAtual = estoques[i];
            String status = "";

            if (qtdAtual == 0) {
                status = "SEM ESTOQUE";
                totalSemEstoque++;
            } else if (qtdAtual >= 1 && qtdAtual <= 4) {
                status = "REPOSIÇÃO URGENTE";
                totalReposicaoUrgente++;
            } else if (qtdAtual >= 5 && qtdAtual <= 9) {
                status = "ESTOQUE CRÍTICO";
                totalEstoqueCritico++;
            } else if (qtdAtual >= 10 && qtdAtual <= 20) {
                status = "ESTOQUE NORMAL";
                totalEstoqueNormal++;
            }

            System.out.println("PRODUTO: " + produtos[i].toUpperCase());
            System.out.println("ESTOQUE: " + qtdAtual);
            System.out.println("STATUS: " + status);
            System.out.println();
        }

        System.out.println("TOTAL ANALISADOS: " + produtos.length);
        System.out.println("TOTAL SEM ESTOQUE: " + totalSemEstoque);
        System.out.println("TOTAL REPOSIÇÃO URGENTE: " + totalReposicaoUrgente);
        System.out.println("TOTAL ESTOQUE CRÍTICO: " + totalEstoqueCritico);
        System.out.println("TOTAL ESTOQUE NORMAL: " + totalEstoqueNormal);
    }
}
