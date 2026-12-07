public class DesafioAula6Ativ8Obj2 {
    public static void main(String[] args) {
        int[] estoque = {15, 0, 8, 0, 20};

        System.out.println("Todos os produtos do estoque:");

        for (int i = 0; i < estoque.length; i++) {
            System.out.println("Produto " + (i + 1) + " -> " + estoque[i] + " unidades");
        }
    }
}