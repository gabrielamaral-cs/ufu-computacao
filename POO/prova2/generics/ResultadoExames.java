package POO.prova2.generics;

public class ResultadoExames<T> {
    private String nome;
    private T resultado;

    public ResultadoExames(String nome, T resultado){
        this.nome = nome;
        this.resultado = resultado;
    }
    
    public T getResultado(){
        return this.resultado;
    }

    public String getNome(){
        return this.nome;
    }

    public void exibirResultado(){
        System.out.println("Exame: " + getNome() + " - " + getResultado());
    }
}
