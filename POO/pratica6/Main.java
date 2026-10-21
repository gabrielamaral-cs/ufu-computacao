package POO.pratica6;

public class Main {

    public static void main(String[] args) {

        Evento evento = new Evento("TechWeek", 6);

        Palestrante p1 = new Palestrante(
                "Homem de Ferro",
                evento,
                "Guerra Infinita Reloaded."
        );

        Ouvinte o1 = new Ouvinte(
                "Marcelo",
                evento
        );

        Voluntario v1 = new Voluntario(
                "Gabriel",
                evento,
                "Auxiliar na organização"
        );

        Organizador org1 = new Organizador(
                "Maria",
                evento
        );

        evento.addParticipante(p1);
        evento.addParticipante(o1);
        evento.addParticipante(v1);
        evento.addParticipante(org1);

        System.out.println(evento.certificados());
    }
}