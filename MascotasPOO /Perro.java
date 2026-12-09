package com.mascotaspoo;

// HERENCIA Perro es un Animal -- reutiliza sus atributos y metodos
public class Perro extends Animal{
   
    public Perro(String nombre, int edad, double peso){
    
        super(nombre, edad, peso);  // Llamar al constructor padre
    }
    
    // POLIMORFISMO sobreescribe el metodo abstracto con su propio sonido
    
    @Override
    public void  hacerSonido(){
        System.out.println(getNombre() + " dice: ¡GUAU GUAU!");
    }
    
    //METODO EXCLUSIVO de Perro (no está en Animal)
    
    public  void moverCola(){
    
        System.out.println(getNombre() + " mueve la cola felizmente ");
    }
    
}
