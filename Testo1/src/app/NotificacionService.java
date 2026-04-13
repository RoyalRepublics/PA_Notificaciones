package app;

import java.util.List;

public class NotificacionService {

    private List<Notificador> notificadores;

    public NotificacionService(List<Notificador> notificadores){
        this.notificadores = notificadores;
    }

    public void notificarUsuario(String usuario, String mensaje){
        for(Notificador n : notificadores){
            n.enviar(usuario, mensaje);
        }
    }
}