public class DesafioAula5Ativ9 {
    public static void main(String[] args) {
        
        int lote = 1;

        for (int i = 1; i <= 50; i++) {
            System.out.printf("NOTEBOOK-%03d%n", i);

            if (i % 10 == 0) {
                System.out.println("LOTE " + lote + " FINALIZADO!");
                lote++;
            }

        }

        System.out.println("Total processado: 50 equipamentos.\nProcessamento concluído com sucesso!");

    }
}
