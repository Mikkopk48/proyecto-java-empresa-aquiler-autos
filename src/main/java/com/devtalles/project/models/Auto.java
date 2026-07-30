package com.devtalles.project.models;

public class Auto extends Vehiculo {
    int cantidadPuertas;
    boolean tieneAireAcondicionado;

    public Auto(
            int cantidadPuertas,
            boolean tieneAireAcondicionado,
            String patente,
            String marca,
            String modelo,
            double precioPorDia,
            boolean disponible) {
        super(patente, marca, modelo, precioPorDia, disponible);
        this.cantidadPuertas = cantidadPuertas;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }


    @Override
    double calcularCostoAlquiler(int dias) {
        double costoBase = precioPorDia * dias;
        double costoFinal = tieneAireAcondicionado ? costoBase * 1.10 : costoBase;

        System.out.println(String.format("El costo del alquiler por %d días es %.2f", dias, costoFinal));
        return costoFinal; // devuelve el valor para reutilizarlo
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
    public void mostrarInformacion() {
        super.mostrarInformacion();
    }
}
