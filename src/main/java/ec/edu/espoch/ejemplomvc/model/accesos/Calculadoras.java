/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.ejemplomvc.model.accesos;

import ec.edu.espoch.ejemplomvc.model.interfaces.InterCalculadora;
import ec.edu.espoch.ejemplomvc.model.objetos.Calculadora;

/**
 *
 * @author PC-02
 */
public class Calculadoras implements InterCalculadora {

    public double sumar(Calculadora calculadora) {
        return calculadora.getNumUno() + calculadora.getNumDos();
    }

}
