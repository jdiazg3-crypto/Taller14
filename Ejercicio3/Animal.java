package Ejercicio3;

class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido.");
    }
}

class Perro extends Animal {
    public void ladrar() {
        System.out.println("El perro está ladrando.");
    }
}

 class Main {
    public static void main(String[] args) {
        Animal miAnimal = new Perro(); 

        miAnimal.hacerSonido(); 




    }
}
