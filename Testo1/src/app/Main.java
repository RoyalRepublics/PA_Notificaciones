package app;

import java.util.Arrays;

public class Main {
    public static void main(String[] args){

        NotificacionService servicio = new NotificacionService(
                Arrays.asList(
                        new EmailService(),
                        new SmsService(),
                        new RedesService()
                )
        );

        servicio.notificarUsuario("el vo", "ola k ase");
    }
}