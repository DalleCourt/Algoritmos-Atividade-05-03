package Exer_05_03;

public class ListaEncadeada<T> {

    private NoLista<T> primeiro;

    // a) construtor
    public ListaEncadeada() {
        primeiro = null;
    }

    // b) get
    public NoLista<T> getPrimeiro() {
        return primeiro;
    }

    // c) inserir no início
    public void inserir(T valor) {

        NoLista<T> novo = new NoLista<>(valor);

        novo.setProximo(primeiro);

        primeiro = novo;
    }

    // d) verificar se está vazia
    public boolean estaVazia() {
        return primeiro == null;
    }

    // e) buscar
    public NoLista<T> buscar(T valor) {

        NoLista<T> atual = primeiro;

        while (atual != null) {

            if (atual.getInfo().equals(valor)) {
                return atual;
            }

            atual = atual.getProximo();
        }

        return null;
    }

    // f) retirar
    public void retirar(T valor) {

        NoLista<T> atual = primeiro;
        NoLista<T> anterior = null;

        while (atual != null) {

            if (atual.getInfo().equals(valor)) {

                if (anterior == null) {
                    primeiro = atual.getProximo();
                } else {
                    anterior.setProximo(atual.getProximo());
                }

                return;
            }

            anterior = atual;
            atual = atual.getProximo();
        }
    }

    // g) obterComprimento
    public int obterComprimento() {

        int contador = 0;
        NoLista<T> atual = primeiro;

        while (atual != null) {
            contador++;
            atual = atual.getProximo();
        }

        return contador;
    }

    // h) obterNo
    public NoLista<T> obterNo(int posicao) {

        if (posicao < 0) {
            throw new IndexOutOfBoundsException();
        }

        int indice = 0;
        NoLista<T> atual = primeiro;

        while (atual != null) {

            if (indice == posicao) {
                return atual;
            }

            indice++;
            atual = atual.getProximo();
        }

        throw new IndexOutOfBoundsException();
    }

    // i) toString
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        NoLista<T> atual = primeiro;

        while (atual != null) {

            sb.append(atual.getInfo());

            if (atual.getProximo() != null) {
                sb.append(",");
            }

            atual = atual.getProximo();
        }

        return sb.toString();
    }
}
