package Ejercicio4;


public class Vehiculo {
    public void mover() {
        System.out.println("El vehículo se está moviendo.");
    }
}


class Coche extends Vehiculo {
    @Override
    public void mover() {
        System.out.println("El coche se mueve por la carretera.");
    }
}


class Bicicleta extends Vehiculo {
    @Override
    public void mover() {
        System.out.println("La bicicleta avanza pedaleando.");
    }
}

