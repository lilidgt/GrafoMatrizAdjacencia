public class Grafo {
    private double m[][];
    public String vertices[];
    public int tamanho;
    //como que faz ser rotulado???????
    public Grafo(int tamanho) {
        this.tamanho = tamanho;
        this.m = new double[tamanho][tamanho]; //isso aqui édo professor msm, sem fontes da minha cabeça
        this.vertices = new String[tamanho];
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                m[i][j] = -1.0;
            }
        }
    }
    public void cria_adjacencia(int i, int j, double P) {
        if (i >= 0 && i < tamanho && j >= 0 && j < tamanho)
        { //checar se esta certo pfv, muito agradecida
            m[i][j] = P; //é direcionado
        }
    }
    public void remove_adjacencia(int i, int j) {
        if (i >= 0 && i < tamanho && j >= 0 && j < tamanho)
        { //é pra por aqui tbm né?? o msm eu digo, n sei se tem checar se tem algo la pq vai ficar - de qualquer forma
            m[i][j] = -1.0; //n sei como q faz essa m... mas no geral é tipo, nao existe adjacencia ente i e j entao ésem conexão ok?? pq n sei como q faz esse bagulho, talvez nde certo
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