package POO.pratica6;

public class Organizador extends Participante {
    public Organizador(String n, Evento e){
        super(n,e);
    }

    @Override 
    public String getCertificado () {
        return "Declaramos que " + getNome() + "organizou o evento: " + getEvento().getNome();
    }
    
}
