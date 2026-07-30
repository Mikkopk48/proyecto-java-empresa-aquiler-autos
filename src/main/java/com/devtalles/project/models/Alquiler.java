package com.devtalles.project.models;

public class Alquiler {
    Cliente cliente;
    Vehiculo vehiculo;
    int cantidadDias;
    double costoTotal;


    public Alquiler(Cliente cliente,
                    Vehiculo vehiculo,
                    int cantidadDias) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehiculo no puede ser nulo");
        }
        if(cantidadDias <= 0){
            throw new IllegalArgumentException("La cantidad de días debe ser mayor que cero");
        }
        if(!vehiculo.estaDisponible()){
            throw new IllegalArgumentException("El vehiculo no esta disponible");
        }
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.cantidadDias = cantidadDias;
        this.costoTotal = vehiculo.calcularCostoAlquiler(cantidadDias);
        vehiculo.alquilarVehiculo();
    }
    public void imprimirComprobante(){
        System.out.println("===== COMPROBANTE DE ALQUILER =====");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Dni: " + cliente.getDni());
        System.out.println("Marca: " + vehiculo.getMarca());
        System.out.println("Patente: " + vehiculo.getPatente());
        System.out.println("Cantidad de días: " + cantidadDias);
        System.out.println("Costo total: $%.2f%n" + costoTotal);
    }
}
