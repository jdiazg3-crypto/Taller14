package Ejercicio2;

public class Main {
    public static void main(String[] args) {

        Persona p1 = new Persona();
        Persona p2 = new Estudiante("Laura");
        Persona p3 = new Profesor("Andrés");

   
        p1.presentarse();  
        p2.presentarse(); 
        p3.presentarse();  
}
}