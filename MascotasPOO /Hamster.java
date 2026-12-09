package com.mascotaspoo;

/**
 * Hamster: nueva subclase de Animal.
 *
 * HERENCIA: reutiliza nombre, edad y peso de Animal.
 * Aporta un atributo propio (pesoAlmacenado) y comportamientos propios de su especie.
 */
public class Hamster extends Animal {

    // ENCAPSULAMIENTO: comida almacenada en las mejillas, en gramos
    private double pesoAlmacenado;

    // CONSTRUCTOR
    // super() guarda nombre, edad y peso; el setter valida pesoAlmacenado al crear el objeto.
    public Hamster(String nombre, int edad, double peso, double pesoAlmacenado) {
        super(nombre, edad, peso);
        setPesoAlmacenado(pesoAlmacenado);
    }

    // GETTER
    public double getPesoAlmacenado() {
        return pesoAlmacenado;
    }

    // SETTER CON VALIDACIÓN
    // DECISIÓN DE DISEÑO: si se introduce un valor negativo, se muestra un error y el peso
    // almacenado pasa a 0.0, AUNQUE antes hubiera comida guardada. Se elige 0.0 (y no
    // mantener el valor anterior) porque es lo que pide el enunciado y porque así el
    // setter se comporta igual al crear el objeto y al modificarlo después: un valor
    // inválido siempre deja el atributo en un estado seguro y predecible (0.0).
    public void setPesoAlmacenado(double pesoAlmacenado) {
        if (pesoAlmacenado >= 0) {
            this.pesoAlmacenado = pesoAlmacenado;
        } else {
            System.out.println("ERROR: el peso almacenado no puede ser negativo. Se asigna 0.0");
            this.pesoAlmacenado = 0.0;
        }
    }

    // POLIMORFISMO: implementa el método abstracto de Animal a su manera
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Squeak squeak!");
    }

    // SOBRESCRITURA: comportamiento nocturno del hámster
    @Override
    public void dormir() {
        System.out.println(getNombre() + " duerme de día... ¡pero por la noche no para!");
    }

    // MÉTODO EXCLUSIVO de Hamster
    public void correrEnRueda() {
        System.out.println(getNombre() + " está corriendo en su rueda");
    }

    // MÉTODO EXCLUSIVO con lógica: SUMA los gramos a lo que ya hay almacenado,
    // pero solo si la cantidad recibida es mayor que cero.
    public void almacenarComida(double gramos) {
        if (gramos > 0) {
            pesoAlmacenado += gramos;
            System.out.println(getNombre() + " guarda " + gramos + " g en sus mejillas. Total almacenado: "
                    + pesoAlmacenado + " g");
        } else {
            System.out.println("ERROR: la cantidad de comida debe ser mayor que 0. No se modifica el valor almacenado");
        }
    }

    // MÉTODO EXCLUSIVO: vacía las mejillas (pone el peso a 0.0) e informa de lo que se ha comido
    public void vaciarMejillas() {
        double comida = pesoAlmacenado;   // se guarda antes de borrarlo, para poder informar
        pesoAlmacenado = 0.0;
        System.out.println(getNombre() + " se ha comido los " + comida + " g de comida almacenada");
    }
}
