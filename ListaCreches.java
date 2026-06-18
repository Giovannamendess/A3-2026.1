/**
 * Nó da lista simplesmente encadeada de creches.
 */
public class Creche {
    public int    id;
    public String nome;
    public Creche proximo;

    public Creche(int id, String nome) {
        this.id      = id;
        this.nome    = nome;
        this.proximo = null;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nome;
    }
}
