package POO.pratica10;

public class TestePilhaGenerics {

    public static void main(String[] args) {

        Pilha<String> pilha = new Pilha<>();

        pilha.push("Java");
        pilha.push("Python");

        // pilha.push(10);

        String valor1 = pilha.pop();
        String valor2 = pilha.pop();

        System.out.println(valor1);
        System.out.println(valor2);
        System.out.println(pilha.isEmpty());
    }
}