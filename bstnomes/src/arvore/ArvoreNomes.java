package arvore;

public class ArvoreNomes {
    private No raiz;

    // Inserir nome
    public void inserir(String nome) {
        raiz = inserirRec(raiz, nome);
    }

    private No inserirRec(No atual, String nome) {
        if (atual == null) {
            return new No(nome);
        }

        if (nome.compareToIgnoreCase(atual.nome) < 0) {
            atual.esquerda = inserirRec(atual.esquerda, nome);
        } else if (nome.compareToIgnoreCase(atual.nome) > 0) {
            atual.direita = inserirRec(atual.direita, nome);
        } else {
            // Nome repetido → aumenta contador
            atual.repeticoes++;
        }
        return atual;
    }

    // Listar em ordem alfabética
    public void listarEmOrdem() {
        listarEmOrdemRec(raiz);
        System.out.println();
    }

    private void listarEmOrdemRec(No atual) {
        if (atual != null) {
            listarEmOrdemRec(atual.esquerda);
            System.out.print(atual.nome + " (" + atual.repeticoes + ") ");
            listarEmOrdemRec(atual.direita);
        }
    }

    // Listar em ordem decrescente
    public void listarReversa() {
        listarReversaRec(raiz);
        System.out.println();
    }

    private void listarReversaRec(No atual) {
        if (atual != null) {
            listarReversaRec(atual.direita);
            System.out.print(atual.nome + " (" + atual.repeticoes + ") ");
            listarReversaRec(atual.esquerda);
        }
    }

    // Buscar um nome
    public boolean buscar(String nome) {
        return buscarRec(raiz, nome);
    }

    private boolean buscarRec(No atual, String nome) {
        if (atual == null) {
            return false;
        }

        if (nome.equalsIgnoreCase(atual.nome)) {
            return true;
        } else if (nome.compareToIgnoreCase(atual.nome) < 0) {
            return buscarRec(atual.esquerda, nome);
        } else {
            return buscarRec(atual.direita, nome);
        }
    }

    // Contar total de nomes (considerando repetições)
    public int contarNomes() {
        return contarRec(raiz);
    }

    private int contarRec(No atual) {
        if (atual == null) return 0;
        return atual.repeticoes + contarRec(atual.esquerda) + contarRec(atual.direita);
    }
}
