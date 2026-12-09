package com.mascotaspoo;

/**
 * Pez: nueva subclase de Animal.
 *
 * HERENCIA: reutiliza nombre, edad y peso de Animal (con sus getters y setters).
 * Aporta un atributo propio (tipoAgua) y comportamientos propios de su especie.
 */
public class Pez extends Animal {

    // ENCAPSULAMIENTO: atributo privado; solo se toca mediante getter y setter
    private String tipoAgua;

    // CONSTRUCTOR
    // Primero llama al constructor del padre con super() para guardar nombre, edad y peso.
    // Después usa el setter (no una asignación directa) para que tipoAgua también
    // se valide al CREAR el objeto.
    public Pez(String nombre, int edad, double peso, String tipoAgua) {
        super(nombre, edad, peso);
        setTipoAgua(tipoAgua);
    }

    // GETTER
    public String getTipoAgua() {
        return tipoAgua;
    }

    // SETTER CON VALIDACIÓN
    // Solo se aceptan "dulce" y "salada". Cualquier otro valor muestra un error y
    // deja "dulce" por defecto. Se usa "literal".equals(variable) para comparar textos
    // (no ==) y para que no falle si llega null.
    public void setTipoAgua(String tipoAgua) {
        if ("dulce".equals(tipoAgua) || "salada".equals(tipoAgua)) {
            this.tipoAgua = tipoAgua;
        } else {
            System.out.println("ERROR: el tipo de agua solo puede ser dulce o salada. Se asigna dulce");
            this.tipoAgua = "dulce";
        }
    }

    // POLIMORFISMO: implementa el método abstracto de Animal a su manera
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ... (silencio bajo el agua)");
    }

    // SOBRESCRITURA: cambia el dormir() heredado de Animal
    @Override
    public void dormir() {
        System.out.println(getNombre() + " descansa flotando sin cerrar los ojos...");
    }

    // MÉTODO EXCLUSIVO de Pez (no existe en Animal)
    public void nadar() {
        System.out.println(getNombre() + " está nadando en agua " + tipoAgua);
    }

    // MÉTODO EXCLUSIVO con bucle: imprime tantas burbujas como indique "cantidad"
    public void soltarBurbujas(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("ERROR: la cantidad de burbujas debe ser mayor que 0");
            return;   // termina el método sin hacer nada más
        }

        System.out.print(getNombre() + " suelta " + cantidad + " burbujas: ");
        for (int i = 0; i < cantidad; i++) {
            System.out.print("o ");   // una burbuja por vuelta del bucle
        }
        System.out.println();
    }
}
