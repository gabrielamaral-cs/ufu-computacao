package POO.pratica5.biblioteca.pilha;


public class Pilha {

    private int[] dados;
    private int topo; 

    public Pilha(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        this.dados = new int[capacidade];
        this.topo = 0;
    }

    public void push(int valor) {
        if (estaCheia()) {
            throw new IllegalStateException("Pilha cheia.");
        }
        dados[topo++] = valor;
    }

    public int pop() {
        if (estaVazia()) {
            throw new IllegalStateException("Pilha vazia.");
        }
        return dados[--topo];
    }

    public int espiar() {
        if (estaVazia()) {
            throw new IllegalStateException("Pilha vazia.");
        }
        return dados[topo - 1];
    }

    public boolean estaVazia() {
        return topo == 0;
    }

    public boolean estaCheia() {
        return topo == dados.length;
    }

    public int tamanho() {
        return topo;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < topo; i++) {
            sb.append(dados[i]);
            if (i < topo - 1) {
                sb.append(", ");
            }
        }
        return sb.append("] <- topo").toString();
    }
}

