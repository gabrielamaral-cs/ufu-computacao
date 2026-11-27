package POO.prova1.simulado;

public class Livro{
    private String titulo;
    private String autor;
    private int quantidade;

    public Livro(String nome, String autor, int quantidade){
        this.titulo = nome;
        this.autor = autor;
        this.quantidade = quantidade;
    }

    public boolean emprestar(int quantidade){
        if(this.quantidade >= quantidade){
            this.quantidade = this.quantidade - quantidade;
            return true;
        }
        return false;
    }

    public void devolver(int quantidade){
        this.quantidade = this.quantidade + quantidade;
    }

    public int consultarExemplares(){
        return this.quantidade;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public String getAutor(){
        return this.autor;
    }

    
}
