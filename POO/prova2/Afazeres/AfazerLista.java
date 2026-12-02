package POO.prova2.Afazeres;

import java.util.ArrayList;
import java.util.List;


public class AfazerLista {
    private List<Afazer> afazeres = new ArrayList<>();

    public void adicionar(Afazer a){
        afazeres.add(a);
    }

    public void imprimir(){
        for(Afazer a : afazeres){
            a.imprimir();
        }
    }
}
