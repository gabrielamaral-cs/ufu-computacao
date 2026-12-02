package POO.prova2.Afazeres;

public abstract class Afazer {
    private String descricao;
    private boolean feito;

    public Afazer(String descricao, boolean feito){
        this.descricao = descricao;
        this.feito = feito;
    }

    public String getDescricao(){
        return this.descricao;
    }

    public boolean getFeito(){
        return this.feito;
    }

    public abstract void imprimir();

}
