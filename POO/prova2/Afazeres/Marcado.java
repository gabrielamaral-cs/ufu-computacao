package POO.prova2.Afazeres;

public class Marcado extends Afazer {
    private String dataInicio;
    private String dataFim;
    private String horaInicio;
    private String horaFim;

    public Marcado(String descricao, boolean feito, String dataInicio, String dataFim, String horaInicio, String horaFim){
        super(descricao, feito);
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
    }

    public String getHoraInicio(){
        return this.horaInicio;
    }

    public String getHoraFim(){
        return this.horaFim;
    }

    public String getDataInicio(){
        return this.dataInicio;
    }

    public String getDataFim(){
        return this.dataFim;
    }

    public void imprimir(){
        System.out.println(getDescricao());
        System.out.println(getFeito());
        System.out.println(getDataInicio());
        System.out.println(getHoraInicio());
        System.out.println(getDataFim());
        System.out.println(getHoraFim());
    }
    
}
