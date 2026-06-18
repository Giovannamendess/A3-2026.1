/**
 * Lista simplesmente encadeada de arestas (conexões com distância).
 * Não utiliza nenhuma estrutura nativa do Java.
 */
public class ListaArestas {

    private Aresta cabeca;

    public ListaArestas() {
        cabeca = null;
    }

    /** Insere uma aresta no final da lista (evita duplicatas). */
    public void inserir(int origem, int destino, double distanciaKm) {
        if (buscar(origem, destino) != null) return; // já existe
        Aresta nova = new Aresta(origem, destino, distanciaKm);
        if (cabeca == null) {
            cabeca = nova;
        } else {
            Aresta atual = cabeca;
            while (atual.proxima != null) atual = atual.proxima;
            atual.proxima = nova;
        }
    }

    /**
     * Busca a distância entre duas creches (em qualquer direção).
     * @return aresta encontrada ou null
     */
    public Aresta buscar(int a, int b) {
        Aresta atual = cabeca;
        while (atual != null) {
            if ((atual.origem == a && atual.destino == b) ||
                (atual.origem == b && atual.destino == a)) return atual;
            atual = atual.proxima;
        }
        return null;
    }

    /**
     * Retorna as arestas que partem de 'idCreche', ordenadas por distância
     * (insertion sort manual — sem Collections).
     */
    public Aresta[] vizinhosOrdenados(int idCreche, int totalCreches) {
        // Primeiro, conta quantos vizinhos existem
        int count = 0;
        Aresta atual = cabeca;
        while (atual != null) {
            if (atual.origem == idCreche || atual.destino == idCreche) count++;
            atual = atual.proxima;
        }

        if (count == 0) return new Aresta[0];

        // Coleta em array auxiliar (manual, sem ArrayList)
        Aresta[] resultado = new Aresta[count];
        int idx = 0;
        atual = cabeca;
        while (atual != null) {
            if (atual.origem == idCreche || atual.destino == idCreche) {
                resultado[idx++] = atual;
            }
            atual = atual.proxima;
        }

        // Insertion sort por distância
        for (int i = 1; i < resultado.length; i++) {
            Aresta chave = resultado[i];
            int j = i - 1;
            while (j >= 0 && resultado[j].distanciaKm > chave.distanciaKm) {
                resultado[j + 1] = resultado[j];
                j--;
            }
            resultado[j + 1] = chave;
        }
        return resultado;
    }

    public Aresta getCabeca() { return cabeca; }
}
