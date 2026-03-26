/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a02;

/**
 *
 * @author Alejandro
 */
class PagoBizum implements MetodoPago {
    private String telefono;

    public PagoBizum(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public void procesarPago(double importe) {
        System.out.println("Solicitando Bizum de " + importe + "€ al número " + telefono + "...");
        System.out.println("Bizum aceptado.");
    }
}
