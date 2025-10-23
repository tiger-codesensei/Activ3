/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package polimorfismo.ejercicio2;

public class MainEjercicio2 {
    public static void main(String[] args) {
        System.out.println("\n--- Ejercicio 2: Personas ---");
        Persona estudiante = new Estudiante(); 
        Persona profesor = new Profesor();

        estudiante.presentarse(); 
        profesor.presentarse(); 
    }
}