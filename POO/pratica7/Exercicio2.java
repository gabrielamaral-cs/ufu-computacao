package POO.pratica7;


interface Notificador {
    void enviar(String mensagem);
}

class NotificadorEmail implements Notificador {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando E-mail: " + mensagem);
    }
}

class NotificadorSMS implements Notificador {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando SMS: " + mensagem);
    }
}

class NotificadorPush implements Notificador {

    @Override
    public void enviar(String mensagem) {
        System.out.println("Enviando Push Notification: " + mensagem);
    }
}

class ServicoAlerta {
    private Notificador notificador;

    public ServicoAlerta(Notificador notificador) {
        this.notificador = notificador;
    }

    public void alertaCritico(String mensagem) {
        notificador.enviar("Alerta Crítico: " + mensagem);
    }
}

public class Exercicio2 {
    public static void main(String[] args) {

        ServicoAlerta alertaEmail =
            new ServicoAlerta(new NotificadorEmail());

        ServicoAlerta alertaSMS =
            new ServicoAlerta(new NotificadorSMS());

        ServicoAlerta alertaPush =
            new ServicoAlerta(new NotificadorPush());

        alertaEmail.alertaCritico("Falha no servidor!");

        alertaSMS.alertaCritico("Tentativa de acesso suspeita!");

        alertaPush.alertaCritico("Falha de seguranca no sistema!");
    }
}
