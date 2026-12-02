package POO.prova2.Afazeres;

public class NaoMarcado extends Afazer {
    public NaoMarcado(String descricao, boolean feito){
        super(descricao, feito);
    }

    @Override 
    public void imprimir(){
        System.out.println(getDescricao());
        System.out.println(getFeito());
    }
}
