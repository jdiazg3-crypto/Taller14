package Ejercicio2;

public class Persona {

    public void presentarse() {
        System.out.println("Hola, soy una persona.");
    }
}

class Estudiante extends Persona {
    private String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void presentarse() {
        System.out.println("Hola, soy el estudiante " + nombre + ".");
    }
}


class Profesor extends Persona {
    private String nombre;

    public Profesor(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void presentarse() {
        System.out.println("Hola, soy el profesor " + nombre + ".");
    }
}
