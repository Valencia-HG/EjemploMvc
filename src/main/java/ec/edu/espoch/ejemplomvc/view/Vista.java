package ec.edu.espoch.ejemplomvc.view;

import ec.edu.espoch.ejemplomvc.controller.ControlCalculadora;

public class Vista {

    private String numUno;
    private String numDos;

    private ControlCalculadora controlador;

    public Vista() {
        controlador = new ControlCalculadora(this);
    }

    public String getNumDos() {
        return numDos;
    }

    public void setNumDos(String numDos) {
        this.numDos = numDos;
    }

    public String getNumUno() {
        return numUno;
    }

    public void setNumUno(String numUno) {
        this.numUno = numUno;
    }

    public void mostrar(Double resultado) {
        System.out.println("El resultado es: " + resultado);

    }

    public void boton() {
        controlador.controller();
    }

    public void mostrarError() {
        System.out.println("Error, los datos estan incorrectos");
    }

    public String enviarNUmero(String numUno) {
        return numUno;
    }

}
