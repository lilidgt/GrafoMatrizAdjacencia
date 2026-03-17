public class Main {
    public static void main(String[] args) {
        Grafo g = new Grafo(6);
        //isso aqui é da parte 1, n tenho certeza se precisaser assim, mas achei melhor colocar
        for (int a = 0; a <= 5; a++) {
            for (int b = 0; b <= 5; b++) {
                if ((a * a + b * b) <= 12) {
                    g.cria_adjacencia(a, b, 1.0);
                }
            }
        }
        System.out.println("Matriz:");
        g.imprime_adjacencias();
        System.out.println("\nRemovendo oq estiver nas posições 2:");
        g.remove_adjacencia(2, 2);
        g.imprime_adjacencias();
    }
}
