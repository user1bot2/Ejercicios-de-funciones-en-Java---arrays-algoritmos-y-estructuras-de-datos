import java.util.ArrayList;
import java.util.Arrays;

public class functions {

    public static void main(String[] args) {
        // Ejemplo: enviar múltiples emails con un bucle
        for (int index = 0; index <= 5; index++) {
            sendEmail();
        }

        // Enviar email a un usuario específico
        sendEmailToUser("ejemplo@ejemplo.com");

        // Sobrecarga: enviar con nombre y email
        sendEmailToUser("ejemplo@ejemplo.com", "Juan");

        // Enviar a múltiples usuarios
        ArrayList<String> emails = new ArrayList<>(Arrays.asList(
                "user1@email.com", "user2@email.com", "user3@email.com"
        ));
        sendEmailToUser(emails);

        // Ejemplo de función con retorno
        boolean enviado = sendEmailWithState("test@test.com");
        System.out.println("¿Email enviado? " + enviado);

        // Ejemplo con email vacío
        boolean enviadoVacio = sendEmailWithState("");
        System.out.println("¿Email vacío enviado? " + enviadoVacio);
    }

    // Función sin parámetros ni retorno
    public static void sendEmail() {
        System.out.println("Enviar email");
    }

    // Función con 1 parámetro, sin retorno
    public static void sendEmailToUser(String email) {
        System.out.println("Enviar email a " + email);
    }

    // Función con 2 parámetros, sin retorno (SOBRECARGA)
    public static void sendEmailToUser(String email, String name) {
        System.out.println("Enviar email a " + name + " (" + email + ")");
    }

    // Función con ArrayList, sin retorno (SOBRECARGA)
    public static void sendEmailToUser(ArrayList<String> emails) {
        for (String email : emails) {
            if (!email.isEmpty()) {
                System.out.println("Enviar email a " + email);
            }
        }
    }

    // Función CON retorno (boolean)
    public static boolean sendEmailWithState(String email) {
        if (email.isEmpty()) {
            return false;
        }
        System.out.println("Enviar email a " + email);
        return true;
    }
}