package arvore;

public class Main {
    public static void main(String[] args) {
        ArvoreNomes arvore = new ArvoreNomes();

        // Inserindo nomes
        arvore.inserir("Maria");
        arvore.inserir("Ana");
        arvore.inserir("João");
        arvore.inserir("Pedro");
        arvore.inserir("Bruno");
        arvore.inserir("Carla");

        // Inserindo nomes repetidos (teste desafio extra)
        arvore.inserir("Ana");
        arvore.inserir("Maria");
        arvore.inserir("Ana");

        System.out.println("Nomes em ordem alfabética:");
        arvore.listarEmOrdem();

        System.out.println("Nomes em ordem decrescente:");
        arvore.listarReversa();

        System.out.println("Buscar 'João': " + arvore.buscar("João"));
        System.out.println("Buscar 'Lucas': " + arvore.buscar("Lucas"));

        System.out.println("Total de nomes (contando repetições): " + arvore.contarNomes());
    }
}
