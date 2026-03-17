public class Grafo {
    private double m[][];
    public String vertices[];
    public int tamanho;
    
    public Grafo(int tamanho) {
        this.tamanho = tamanho;
        this.m = new double[tamanho][tamanho];
        this.vertices = new String[tamanho];
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                m[i][j] = -1.0;
            }
        }
    }
    public void cria_adjacencia(int i, int j, double P) {
        if (i >= 0 && i < tamanho && j >= 0 && j < tamanho)
        { 
            m[i][j] = P;
        }
    }
    public void remove_adjacencia(int i, int j) {
        if (i >= 0 && i < tamanho && j >= 0 && j < tamanho)
        {
            m[i][j] = -1.0;
        }
    }
    public void imprime_adjacencias() {
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                if (m[i][j] == -1.0) {
                    System.out.print(" -- ");
                } else {
                    System.out.print(" " + m[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}
