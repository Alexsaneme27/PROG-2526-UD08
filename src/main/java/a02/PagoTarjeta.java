/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a02;

/**
 *
 * @author Alejandro
 */
class PagoTarjeta implements MetodoPago {
    private String numTarjeta;

    public PagoTarjeta(String numTarjeta) {
        this.numTarjeta = numTarjeta;
    }

    @Override
    public void procesarPago(double importe) {
        System.out.println("Conectando con el TPV para la tarjeta " + numTarjeta + "...");
        System.out.println("Pago con tarjeta autorizado.");
    }
}
