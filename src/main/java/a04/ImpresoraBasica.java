/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a04;

/**
 *
 * @author Alejandro
 */
class ImpresoraBasica implements Imprimible {
    
    @Override
    public void imprimir(String documento) {
        System.out.println("Imprimiendo en blanco y negro: " + documento);
    }
    
    public void imprimirDobleCara(String documento) {
        System.out.println("Imprimiendo en doble cara: " + documento);
    }
}
