/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package polimorfismo.ejercicio3;

import polimorfismo.ejercicio3.Animal;

public class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro ladra.");
    }

    public void correr() { // Método exclusivo de Perro
        System.out.println("El perro está corriendo.");
    }
}