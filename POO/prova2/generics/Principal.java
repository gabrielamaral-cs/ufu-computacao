package POO.prova2.generics;

public class Principal {
    public static void main(String[] args) {
        ResultadoExames<Double> a = new ResultadoExames<>("Obesidade", 92.2);
        ResultadoExames<String> b = new ResultadoExames<>("Palmeirense", "Sem mundial");

        a.exibirResultado();
        b.exibirResultado();
    }
    
}
