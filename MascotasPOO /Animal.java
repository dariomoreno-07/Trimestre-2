package com.mascotaspoo;

import java.util.ArrayList;
import java.util.List;

public abstract class Animal {
    
    //ENCAPSULAMIENTO
    //Atributos privados solo accesibles dentro de la clase
    //El resto del programa debes usar metodos getter y setter
    private String nombre;
    private  int edad;
    private double peso;
    
    public  Animal(String nombre, int edad, double peso){
     this.nombre = nombre;
     this.edad = edad;
     setPeso(peso); // Usamo el setter para que valide desde el constructor
     
    }
    
    // Getters
    public String getNombre(){
        return nombre;
    }
    
     public int getEdad(){
        return edad;
     
    }
     
     public  double getPeso(){
      return peso;
     }
     
     
    // Setters con validación (protegen  el estado del objeto)
     public  void setNombre (String nombre) {
      if (nombre != null && !nombre.isEmpty()) this.nombre = nombre;
     }
     
     public void setEdad (int edad){
         if (edad >= 0) this.edad = edad;
     }
     
     public void setPeso(double peso){
         if ( peso > 0){
             this.peso = peso;
         }else {
             System.out.println(" ERROR: El peso no puede ser negativo. Se asigna 1.0 por defecto");
             this.peso = 1.0;
         }
     }
     
     //ABSTRACCION
     // Metodo sin cuerpo ya que cada subclase lo va a tener que implementar
     // No sabemos como suena un animal generico pero se que hace ruido
     
     public  abstract  void hacerSonido();
     
     //Metodo concreto que las subclases va ha heredar sin reescribir
     
     public void dormir(){
         System.out.println(nombre + " esta durmiendo...zzzz");
    }
     
     //Metodo toString para imprimir la info del animal facilmente
     
     @Override
     public  String toString(){
         return getNombre() + " (Edad: " + getEdad() + " años, Peso: " + getPeso() + " Kg)";
     }
     
        // ------ Main ----
    
     public static void main(String[] args) {
         // POLIMORFISMO (referencias)
         // Variables de tipo Animal va a apuntar a los objetos Perro/Gato/Pajaro
         
         List<Animal> animales = new  ArrayList<>();
         
         animales.add(new Perro("Rocky", 3, 12.5));
         animales.add(new Gato("Michi", 2, 4.2));
         animales.add(new Pajaro("Piolin", 1, 0.5));
         animales.add(new Pez("Nemo", 1, 0.2, "salada"));      // posición 3
         animales.add(new Hamster("Boli", 1, 0.15, 10.0));     // posición 4
         
         
         System.out.println("---POLISMORFISMO Y HERENCIA ");
         for (Animal a : animales){
             System.out.println("--- Ficha: " + a.toString() + " ---");
             a.hacerSonido();  // se decide en ejecucion segun el objeto real 
             a.dormir();  // Se hereda directamente
         
         System.out.println();
         
         }
        // MÉTODOS EXCLUSIVOS Y VALIDACIONES DE PEZ Y HÁMSTER
        System.out.println("--- MÉTODOS EXCLUSIVOS DE PEZ Y HÁMSTER ---");

        // Pez
        // animales.get(3) devuelve un Animal; el cast (Pez) permite usar los métodos propios del pez
        Pez pez = (Pez) animales.get(3);

        pez.nadar();
        pez.soltarBurbujas(5);

        System.out.println("Tipo de agua: " + pez.getTipoAgua());

        pez.setTipoAgua("mar");   // valor inválido: el setter lo rechaza y deja "dulce"

        System.out.println("Tipo de agua tras la validación: "
                + pez.getTipoAgua());

        // Hámster
        Hamster hamster = (Hamster) animales.get(4);

        hamster.correrEnRueda();
        hamster.almacenarComida(15.0);   // 10.0 que tenía + 15.0 = 25.0

        System.out.println("Comida almacenada: "
                + hamster.getPesoAlmacenado() + " g");

        hamster.setPesoAlmacenado(-5);   // valor inválido: error y se asigna 0.0

        System.out.println("Tras setPesoAlmacenado(-5): "
                + hamster.getPesoAlmacenado() + " g");

        hamster.vaciarMejillas();
        System.out.println();

        // ENCAPSULAMIENTO (setter con validacion)
        
         System.out.println("---ENCAPSULAMIENTO EN ACCIÓN---");
         
         Animal primero = animales.get(0);
         
         System.out.println("Peso actual de " + primero.getNombre() + " : " + primero.getPeso());
         
         primero.setPeso(-10);
         
         System.out.println("Peso tras intentar poner -10 " + primero.getPeso());
         
         System.out.println("Edad actual de " + primero.getNombre() + " : " + primero.getEdad());
         
         primero.setEdad(-5); // Intento invalido el setter lo rechaza 
         
         System.out.println(" Tras setEdad(-5): " + primero.getEdad()); // sigue siendo 3
         
         primero.setEdad(4); // valido si cambia
         
         System.out.println(" Tras setEdad(4)" + primero.getEdad()); // cambia a 4


         
    }
}
