/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package polimorfismo.ejercicio1;

import polimorfismo.ejercicio1.Figura;

public class Rectangulo extends Figura {
    private double ancho = 4.0;
    private double alto = 6.0;

    @Override
    public void calcularArea() {
        double area = ancho * alto;
        System.out.printf("El rectángulo tiene un área de: %.2f%n", area);
    }
}