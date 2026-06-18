/**
 * Nó da lista simplesmente encadeada de arestas (conexões com distância).
 * Cada aresta representa uma conexão bidirecional entre duas creches.
 */
public class Aresta {
    public int    origem;
    public int    destino;
    public double distanciaKm;
    public Aresta proxima;

    public Aresta(int origem, int destino, double distanciaKm) {
        this.origem      = origem;
        this.destino     = destino;
        this.distanciaKm = distanciaKm;
        this.proxima     = null;
    }
}
