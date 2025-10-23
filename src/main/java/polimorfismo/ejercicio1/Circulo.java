/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package polimorfismo.ejercicio1;

public class Circulo extends Figura {
    private double radio = 5.0;

    @Override
    public void calcularArea() {
        double area = Math.PI * radio * radio;
        System.out.printf("El círculo tiene un área de: %.2f%n", area);
    }
}