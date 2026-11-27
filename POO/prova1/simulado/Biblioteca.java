package POO.prova1.simulado;

public class Biblioteca {
    private int quantidadeLivros;
    private Livro[] livros;

    public Biblioteca(int capacidade){
        this.livros = new Livro[capacidade];
        this.quantidadeLivros = 0;
    }

    public boolean cadastrarLivro(Livro l){
        if(quantidadeLivros < this.livros.length && l!=null){
            livros[quantidadeLivros] = l;
            setQuantidade(1);
            return true;
            
        }

        return false;
    }
    
    public void setQuantidade(int q){
        this.quantidadeLivros = this.quantidadeLivros +q;
    }
}
