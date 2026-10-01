package POO.pratica5.biblioteca.fila;

public class Fila {

    private int[] dados;
    private int inicio;
    private int tamanho;

    public Fila(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        this.dados = new int[capacidade];
        this.inicio = 0;
        this.tamanho = 0;
    }

    public void enfileirar(int valor) {
        if (estaCheia()) {
            throw new IllegalStateException("Fila cheia.");
        }
        int fim = (inicio + tamanho) % dados.length;
        dados[fim] = valor;
        tamanho++;
    }

    public int desenfileirar() {
        if (estaVazia()) {
            throw new IllegalStateException("Fila vazia.");
        }
        int valor = dados[inicio];
        inicio = (inicio + 1) % dados.length;
        tamanho--;
        return valor;
    }

    public int espiar() {
        if (estaVazia()) {
            throw new IllegalStateException("Fila vazia.");
        }
        return dados[inicio];
    }

    public boolean estaVazia() {
        return tamanho == 0;
    }

    public boolean estaCheia() {
        return tamanho == dados.length;
    }

    public int tamanho() {
        return tamanho;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("inicio -> [");
        for (int i = 0; i < tamanho; i++) {
            sb.append(dados[(inicio + i) % dados.length]);
            if (i < tamanho - 1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }
}
