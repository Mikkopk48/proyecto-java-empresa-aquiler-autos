package com.devtalles.project.models;

abstract class Vehiculo {
    String patente;
    String marca;
    String modelo;
    double precioPorDia;
    boolean disponible;

    public Vehiculo(String patente,
                    String marca,
                    String modelo,
                    double precioPorDia,
                    boolean disponible) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.precioPorDia = precioPorDia;
        this.disponible = disponible;
    }

    public void alquilarVehiculo() {
        if (disponible) {
            disponible = false;
            System.out.println("El vehículo ha " + marca + " " + patente + " " + modelo + " sido alquilado");
        } else {
            System.out.println("El vehículo no está disponible");
        }
    }

    public void devolverVehiculo() {
        if (!disponible) {
            disponible = true;
            System.out.println("El vehículo ha " + marca + " " + patente + " " + modelo + " está disponible");
        } else {
            System.out.println("El vehículo ya estaba disponible");
        }
    }

    abstract double calcularCostoAlquiler(int dias);

    public void mostrarInformacion() {

    }

    boolean estaDisponible() {
        System.out.println(disponible ? "Está disponible" : "No está disponible");
        return disponible;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecioPorDia() {
        return precioPorDia;
    }

    public void setPrecioPorDia(double precioPorDia) {
        this.precioPorDia = precioPorDia;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}
