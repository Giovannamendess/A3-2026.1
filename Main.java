/**
 * Lista simplesmente encadeada de creches.
 * Não utiliza nenhuma estrutura nativa do Java (sem ArrayList, LinkedList, etc.).
 */
public class ListaCreches {

    private Creche cabeca;
    private int    tamanho;

    public ListaCreches() {
        cabeca   = null;
        tamanho  = 0;
    }

    /** Insere uma creche no final da lista. */
    public void inserir(int id, String nome) {
        Creche novo = new Creche(id, nome);
        if (cabeca == null) {
            cabeca = novo;
        } else {
            Creche atual = cabeca;
            while (atual.proximo != null) atual = atual.proximo;
            atual.proximo = novo;
        }
        tamanho++;
    }

    /** Retorna a creche pelo id, ou null se não existir. */
    public Creche buscarPorId(int id) {
        Creche atual = cabeca;
        while (atual != null) {
            if (atual.id == id) return atual;
            atual = atual.proximo;
        }
        return null;
    }

    /** Retorna a creche pelo nome (case-insensitive), ou null se não existir. */
    public Creche buscarPorNome(String nome) {
        Creche atual = cabeca;
        while (atual != null) {
            if (atual.nome.equalsIgnoreCase(nome)) return atual;
            atual = atual.proximo;
        }
        return null;
    }

    public int getTamanho() { return tamanho; }

    public Creche getCabeca() { return cabeca; }

    /** Lista todas as creches cadastradas. */
    public void listarTodas() {
        Creche atual = cabeca;
        while (atual != null) {
            System.out.println("  " + atual);
            atual = atual.proximo;
        }
    }
}
