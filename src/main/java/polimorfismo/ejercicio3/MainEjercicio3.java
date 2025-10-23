/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfismo.ejercicio3;

public class MainEjercicio3 {
    public static void main(String[] args) {
        System.out.println("\n--- Ejercicio 3: Uso Incorrecto ---");
        
        // 1. Error de Compilación: Intentar invocar un método que no existe en la clase base
        Animal miAnimal = new Perro();
        
        // miAnimal.correr(); 
        /* Si se descomenta la línea anterior, el compilador genera un error 
           porque el método correr() no está definido en Animal. */
        System.out.println("1. Error de Compilación: miAnimal.correr() fallaría porque correr() no existe en Animal.");

        // 2. Mala Práctica: Sobrescribir sin modificar
        Moto miMoto = new Moto();
        System.out.println("\n2. Mala Práctica: Sobrescribir sin modificar");
        miMoto.mover(); 
        
        System.out.println("Explicación: La sobrescritura en Moto es una mala práctica si solo llama a super.mover() sin añadir lógica[cite: 175].");
    }
}