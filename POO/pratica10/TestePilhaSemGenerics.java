package POO.pratica10;

public class TestePilhaSemGenerics {

    public static void main(String[] args) {

        PilhaSemGenerics pilha = new PilhaSemGenerics();

        pilha.push("Java");
        pilha.push(10);
        pilha.push(5.5);

        double valor1 = (Double) pilha.pop();
        int valor2 = (Integer) pilha.pop();

        System.out.println(valor1);
        System.out.println(valor2);

        Integer valor3 = (Integer) pilha.pop();
        System.out.println(valor3);
    }
}