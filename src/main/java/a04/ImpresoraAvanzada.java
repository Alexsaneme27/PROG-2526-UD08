/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04;

/**
 *
 * @author Alejandro
 */
class ImpresoraAvanzada implements Multifuncion {
    
    @Override
    public void imprimir(String documento) {
        System.out.println("Imprimiendo a todo color y alta calidad: " + documento);
    }

    @Override
    public void escanear() {
        System.out.println("Escaneando documento...");
    }
    
}
