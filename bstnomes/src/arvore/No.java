package arvore;

public class No {
    String nome;
    int repeticoes; // conta quantas vezes o nome foi inserido
    No esquerda, direita;

    public No(String nome) {
        this.nome = nome;
        this.repeticoes = 1; // inicializa com 1
        this.esquerda = null;
        this.direita = null;
    }
}
