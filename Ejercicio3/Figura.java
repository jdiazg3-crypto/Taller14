package Ejercicio3;


class Figura {
    public void dibujar() {
        System.out.println("Dibujando una figura genérica...");
    }
}


class Circulo extends Figura {
    @Override
    public void dibujar() {
        System.out.println("Dibujando una figura genérica..."); 
    }
}

class Main{

    public static void main(String[] args) {
        Figura f = new Circulo();
        f.dibujar();
    }
}

