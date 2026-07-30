package com.devtalles.project.models;

public class Motocicleta extends Vehiculo {
    int cilindrada;
    public Motocicleta(String patente,
                       String marca,
                       String modelo,
                       double precioPorDia,
                       boolean disponible) {
        super(patente, marca, modelo, precioPorDia, disponible);
        this.cilindrada = cilindrada;
    }

    @Override
    public void alquilarVehiculo() {
        super.alquilarVehiculo();
    }

    @Override
    public void devolverVehiculo() {
        super.devolverVehiculo();
    }

    @Override
    double calcularCostoAlquiler(int dias) {
        double costoInicial = precioPorDia * dias;
        double costoFinal = cilindrada >= 500 ? costoInicial * 1.15 : costoInicial;
        System.out.println(String.format("El costo final por %d días es %.2f",dias,costoFinal));
        return costoFinal;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
    }
}
