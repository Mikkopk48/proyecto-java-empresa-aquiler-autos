package com.devtalles.project.models;

import java.util.ArrayList;

public class EmpresaAlquiler {
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();
    private ArrayList<Alquiler> alquileres = new ArrayList<>();


//    public EmpresaAlquiler(ArrayList<Vehiculo> vehiculos,
//                           ArrayList<Alquiler> alquileres) {
//        this.vehiculos = vehiculos;
//        this.alquileres = alquileres;
//    }

    void agregarVehiculo(Vehiculo nuevoVehiculo) {
        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equalsIgnoreCase(nuevoVehiculo.getPatente())) {
                throw new IllegalArgumentException("Ya existe un vehiculo con la patente: " + nuevoVehiculo.getPatente());
            }
        }
        vehiculos.add(nuevoVehiculo);
        System.out.println("Vehiculo agregado: " + nuevoVehiculo.getPatente());
    }

    public Vehiculo buscarVehiculoPorPatente(String patenteBuscada) {
        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equalsIgnoreCase(patenteBuscada)) {
                return v;
            }
        }
        return null;
    }

    public void mostrarTodosLosVehiculos() {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados");
        } else {
            for (Vehiculo vehiculo : vehiculos)
                vehiculo.mostrarInformacion();
        }
    }

    public void mostrarVehiculosDisponibles() {
        boolean encontrado = false;
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados");
            return;
        }
        for (Vehiculo vehiculo : vehiculos)
            if (vehiculo.estaDisponible()) {
                vehiculo.mostrarInformacion();
                encontrado = true;
            }
        if (!encontrado) {
            System.out.println("No hay vehiculos disponibles");

        }
    }

    public void registrarAlquiler(Cliente cliente,
                                  String patente,
                                  int cantidadDias) {
        Vehiculo encontrado = null;

        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equalsIgnoreCase(patente)) {
                encontrado = v;
                break;
            }
        }
        if (encontrado == null) {
            System.out.println("El vehículo con patente " + patente + " no existe");
            return;
        }

        if (!encontrado.estaDisponible()) {
            System.out.println("El vehículo con patente " + patente + " no está disponible");
            return;
        }

        Alquiler nuevoAlquiler = new Alquiler(cliente, encontrado, cantidadDias);
        alquileres.add(nuevoAlquiler);
        System.out.println("Se ha añadido un nuevo alquiler a la lista");
        nuevoAlquiler.imprimirComprobante();
    }

    public void devolverVehiculo(String patente) {
        Vehiculo encontrado = null;

        for (Vehiculo v : vehiculos) {
            if (v.getPatente().equalsIgnoreCase(patente)) {
                encontrado = v;
                break;
            }
        }
        if (encontrado == null) {
            System.out.println("El vehículo con patente " + patente + " no existe");
            return;
        }

        if (encontrado.estaDisponible()) {
            System.out.println("El vehículo con patente " + patente + " no está alquilado");
            return;
        }
        if (!encontrado.estaDisponible()) {
            encontrado.devolverVehiculo();
            System.out.println("El vehiculo ha sido devuelto exitosamente");
            return;
        }
    }

    double calcularIngresosTotales(int dias) {
        double total = 0.0;
        for (Alquiler alquiler : alquileres) {
            total += alquiler.vehiculo.calcularCostoAlquiler(dias);
        }
        return total;
    }
}

