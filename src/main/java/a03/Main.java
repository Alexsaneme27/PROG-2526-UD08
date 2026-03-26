/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a03;

/**
 *
 * @author Alejandro
 */
public class Main {
    public static void main(String[] args) {
        
        // Array del tipo de la INTERFAZ
        CanalComunicacion[] centralita = {
            new NotificacionEmail(),
            new NotificacionSMS(),
            new NotificacionPush()
        };
        
        String alerta = "Mantenimiento urgente del servidor a las 00:00h.";
        System.out.println("--- INICIANDO PROTOCOLO DE ALERTA MASIVA ---");
        
        // Recorremos el array polimórfico
        for (CanalComunicacion canal : centralita) {
            canal.enviarNotificacion(alerta); // Cada objeto sabe cómo enviarlo a su manera
        }
    }  
}
