/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a03;

/**
 *
 * @author Alejandro
 */
class NotificacionPush implements CanalComunicacion {
    
    @Override
    public void enviarNotificacion(String mensaje) {
        System.out.println("Lanzando PUSH a la App: " + mensaje);
    }
    
}
