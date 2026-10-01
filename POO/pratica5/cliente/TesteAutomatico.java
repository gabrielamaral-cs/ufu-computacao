package POO.pratica5.cliente;

import POO.pratica5.biblioteca.fila.Fila;
import POO.pratica5.biblioteca.pilha.Pilha;

public class TesteAutomatico {

    public static void main(String[] args) {
        testarPilha();
        System.out.println();
        testarFila();
    }

    private static void testarPilha() {
        System.out.println("=== Teste da Pilha ===");
        Pilha pilha = new Pilha(3);

        pilha.push(10);
        pilha.push(20);
        pilha.push(30);
        System.out.println("Apos 3 push: " + pilha);
        System.out.println("Cheia? " + pilha.estaCheia());

        try {
            pilha.push(40);
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        System.out.println("pop: " + pilha.pop());
        System.out.println("Topo: " + pilha.espiar());
        System.out.println("Pilha: " + pilha);
    }

    private static void testarFila() {
        System.out.println("=== Teste da Fila ===");
        Fila fila = new Fila(3);

        fila.enfileirar(1);
        fila.enfileirar(2);
        fila.enfileirar(3);
        System.out.println("Apos 3 enfileirar: " + fila);
        System.out.println("Cheia? " + fila.estaCheia());

        try {
            fila.enfileirar(4);
        } catch (IllegalStateException e) {
            System.out.println("Erro esperado: " + e.getMessage());
        }

        System.out.println("desenfileirar: " + fila.desenfileirar());
        fila.enfileirar(4);
        System.out.println("Fila: " + fila);
        System.out.println("Inicio: " + fila.espiar());
    }
}
