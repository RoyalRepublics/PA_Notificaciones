package app;

public class RedesService implements Notificador {
    public void enviar(String destinatario, String mensaje){
        System.out.println("Enviando notificacion a redes de " + destinatario + ": " + mensaje);
    }
}