package ec.edu.espoch.ejemplomvc.controller;

import ec.edu.espoch.ejemplomvc.model.accesos.Calculadoras;
import ec.edu.espoch.ejemplomvc.model.interfaces.InterCalculadora;
import ec.edu.espoch.ejemplomvc.model.objetos.Calculadora;
import ec.edu.espoch.ejemplomvc.view.Vista;

public class ControlCalculadora {

    private Calculadora calculadora;
    private Vista vista;

    public ControlCalculadora(Vista vista) {
        calculadora = new Calculadora();
        this.vista = vista;
    }

    InterCalculadora metodosCalcu = new Calculadoras();

    public void controller() {
        try {
            // Mediante .parse se convierte el String a double
            double numeroUno = Double.parseDouble(vista.getNumUno());
            double numeroDos = Double.parseDouble(vista.getNumDos());
            calculadora.setNumUno(numeroUno);
            calculadora.setNumDos(numeroDos);
            double resultado = metodosCalcu.sumar(calculadora);
            vista.mostrar(resultado);

        } catch (Exception e) {
            vista.mostrarError();
        }
    }

}
