/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfismo.ejercicio4;

public class MainEjercicio4 {
    public static void main(String[] args) {
        System.out.println("\n--- Ejercicio 4: Vehículos ---");
        
        Vehiculo vehiculo1 = new Coche();
        Vehiculo vehiculo2 = new Bicicleta();
        
        vehiculo1.mover(); 
        vehiculo2.mover(); 
    }
}