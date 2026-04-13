package app;

public class EmailService implements Notificador {
    public void enviar(String destinatario, String mensaje){
        System.out.println("Enviando Correo a " + destinatario + ": " + mensaje);
    }
}