package POO.pratica5.cliente;

import POO.pratica5.biblioteca.pilha.Pilha;
import java.util.Scanner;

public class TestePilhaInterativo {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Capacidade da pilha: ");
        Pilha pilha = new Pilha(entrada.nextInt());

        int opcao;
        do {
            System.out.println("\n1 - Empilhar (push)");
            System.out.println("2 - Desempilhar (pop)");
            System.out.println("3 - Ver topo");
            System.out.println("4 - Mostrar pilha");
            System.out.println("0 - Sair");
            System.out.print("Opcao: ");
            opcao = entrada.nextInt();

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Valor: ");
                        pilha.push(entrada.nextInt());
                        System.out.println("Valor empilhado.");
                        break;
                    case 2:
                        System.out.println("Removido: " + pilha.pop());
                        break;
                    case 3:
                        System.out.println("Topo: " + pilha.espiar());
                        break;
                    case 4:
                        System.out.println(pilha);
                        break;
                    case 0:
                        System.out.println("Encerrando...");
                        break;
                    default:
                        System.out.println("Opcao invalida.");
                }
            } catch (IllegalStateException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);

        entrada.close();
    }
}
