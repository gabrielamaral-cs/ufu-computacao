package POO.prova2.Afazeres;

public class Main {
    public static void main(String[] args) {
        AfazerLista a = new AfazerLista();
        a.adicionar(new Marcado("consulta medico", false, "1/8/1973", "13:37","7/1/2003", "07:47"));
        a.adicionar(new NaoMarcado("Jogo", false));
        a.imprimir();
    }
}
