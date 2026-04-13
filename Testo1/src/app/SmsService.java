package app;

public class SmsService implements Notificador {
    public void enviar(String destinatario, String mensaje){
        System.out.println("Enviando SMS a " + destinatario + ": " + mensaje);
    }
}