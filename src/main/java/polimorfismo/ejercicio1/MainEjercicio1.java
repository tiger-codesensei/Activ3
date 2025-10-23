/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package polimorfismo.ejercicio1;

import polimorfismo.ejercicio1.Rectangulo;
import polimorfismo.ejercicio1.Figura;
import polimorfismo.ejercicio1.Circulo;

public class MainEjercicio1 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 1: Figuras ---");
        Figura figura1 = new Circulo();
        Figura figura2 = new Rectangulo();
        
        figura1.calcularArea(); 
        figura2.calcularArea(); 
    }
}