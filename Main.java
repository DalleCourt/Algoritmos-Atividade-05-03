package Exer_05_03;

public class Main {

    public static void main(String[] args) {

        ListaEncadeada<Integer> lista = new ListaEncadeada<>();

        System.out.println("Caso 1 - Lista vazia");
        System.out.println(lista.estaVazia());

        lista.inserir(5);

        System.out.println("Caso 2 - Lista não vazia");
        System.out.println(lista.estaVazia());

        lista.inserir(10);
        lista.inserir(15);
        lista.inserir(20);

        System.out.println("\nLista atual:");
        System.out.println(lista);

        System.out.println("\nBuscar 15:");
        System.out.println(lista.buscar(15).getInfo());

        System.out.println("\nComprimento da lista:");
        System.out.println(lista.obterComprimento());

        System.out.println("\nNó da posição 0:");
        System.out.println(lista.obterNo(0).getInfo());

        System.out.println("\nNó da posição 3:");
        System.out.println(lista.obterNo(3).getInfo());

        System.out.println("\nRemover 15");
        lista.retirar(15);

        System.out.println("Lista após remoção:");
        System.out.println(lista);
    }
}

