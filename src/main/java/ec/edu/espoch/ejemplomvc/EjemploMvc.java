package ec.edu.espoch.ejemplomvc;

import ec.edu.espoch.ejemplomvc.view.Vista;

public class EjemploMvc {

    public static void main(String[] args) {

        Vista calcular = new Vista();
        calcular.setNumUno("8");
        calcular.setNumDos("7");
        calcular.boton();
    }
}
