package POO.pratica6;

public class Voluntario extends Participante {
    String atividade;
    public Voluntario (String n, Evento e, String atividade){
        super(n,e);
        this.atividade = atividade;
    }
    public String getAtividade() {
        return atividade;
    }

    @Override 
    public String getCertificado () {
        return "Declaramos que " + getNome() + " foi voluntário da atividade: " + getAtividade() + " do evento: " + getEvento().getNome();
    }
    
}
