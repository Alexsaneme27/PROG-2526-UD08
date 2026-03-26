/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a05;

import a03.CanalComunicacion;

public class Main {
    public static void main(String[] args) {
        
        // Implementación al vuelo:
        CanalComunicacion palomaMensajera = new CanalComunicacion() {
            @Override
            public void enviarNotificacion(String mensaje) {
                System.out.println("La paloma ha llegado con el pergamino: " + mensaje);
            }
        };
        
        // Uso del objeto anónimo
        palomaMensajera.enviarNotificacion("Coo coo: El CEO os saluda");
    }
}
