package com.devtalles.project.models;

public class Main {

    public static void main(String[] args) {

        // 1. Crear la empresa
        EmpresaAlquiler empresa = new EmpresaAlquiler();


        // 2. Crear vehículos
        Auto auto1 = new Auto(
                4,
                true,
                "AA123BB",
                "Toyota",
                "Corolla",
                50000,
                true
        );

        Auto auto2 = new Auto(
                5,
                false,
                "AD111EF",
                "Volkswagen",
                "Gol",
                35000,
                true
        );

        Motocicleta moto1 = new Motocicleta(
                "AB456CD",
                "Honda",
                "CB500",
                30000,
                true
        );

        Motocicleta moto2 = new Motocicleta(
                "AC789DE",
                "Yamaha",
                "MT-07",
                40000,
                true
        );


        // 3. Agregar vehículos
        System.out.println("===== AGREGANDO VEHÍCULOS =====");

        empresa.agregarVehiculo(auto1);
        empresa.agregarVehiculo(auto2);
        empresa.agregarVehiculo(moto1);
        empresa.agregarVehiculo(moto2);


        // 4. Intentar agregar una patente duplicada
//        Auto autoDuplicado = new Auto(
//                4,
//                true,
//                "AA123BB",
//                "Ford",
//                "Focus",
//                45000,
//                true
//        );

//        empresa.agregarVehiculo(autoDuplicado);


        // 5. Mostrar todos los vehículos
        System.out.println("\n===== TODOS LOS VEHÍCULOS =====");
        empresa.mostrarTodosLosVehiculos();
//Aca hay un problema

        // 6. Buscar un vehículo existente
        System.out.println("\n===== BÚSQUEDA DE VEHÍCULO =====");

        Vehiculo vehiculoEncontrado =
                empresa.buscarVehiculoPorPatente("AB456CD");

        if (vehiculoEncontrado != null) {
            System.out.println("Vehículo encontrado:");
            vehiculoEncontrado.mostrarInformacion();
        } else {
            System.out.println("Vehículo no encontrado.");
        }


        // 7. Buscar un vehículo inexistente
        Vehiculo vehiculoInexistente =
                empresa.buscarVehiculoPorPatente("ZZ999ZZ");

        if (vehiculoInexistente == null) {
            System.out.println("No existe un vehículo con patente ZZ999ZZ.");
        }


        // 8. Crear clientes
        Cliente cliente1 = new Cliente(
                "Juan Pérez",
                40123456

        );

        Cliente cliente2 = new Cliente(
                "María González",
                38987654
        );


        // 9. Mostrar datos de los clientes
        System.out.println("\n===== CLIENTES =====");
        cliente1.mostrarDatos();
        cliente2.mostrarDatos();


        // 10. Mostrar vehículos inicialmente disponibles
        System.out.println("\n===== VEHÍCULOS DISPONIBLES =====");
        empresa.mostrarVehiculosDisponibles();
//TODO:Solo muestra esta disponible debe mostrar el vehiculos

        // 11. Registrar alquiler del Toyota
        System.out.println("\n===== PRIMER ALQUILER =====");

        empresa.registrarAlquiler(
                cliente1,
                "AA123BB",
                3
        );


        // 12. Registrar alquiler de la Yamaha
        System.out.println("\n===== SEGUNDO ALQUILER =====");

        empresa.registrarAlquiler(
                cliente2,
                "AC789DE",
                2
        );


        // 13. Intentar alquilar el Toyota nuevamente
        System.out.println("\n===== ALQUILER DE VEHÍCULO OCUPADO =====");

        empresa.registrarAlquiler(
                cliente2,
                "AA123BB",
                4
        );


        // 14. Intentar alquilar un vehículo inexistente
        System.out.println("\n===== ALQUILER DE VEHÍCULO INEXISTENTE =====");

        empresa.registrarAlquiler(
                cliente1,
                "XX000XX",
                2
        );


        // 15. Intentar registrar un alquiler con días inválidos
        System.out.println("\n===== ALQUILER CON DÍAS INVÁLIDOS =====");
//TODO: Aca hay un error con los dias
        try {
            empresa.registrarAlquiler(
                    cliente1,
                    "AB456CD",
                    0
            );
        } catch (IllegalArgumentException error) {
            System.out.println("Error: " + error.getMessage());
        }


        // 16. Mostrar los vehículos disponibles después de alquilar
        System.out.println("\n===== DISPONIBLES DESPUÉS DE LOS ALQUILERES =====");
        empresa.mostrarVehiculosDisponibles();
//TODO: no muestra nada

        // 17. Devolver el Toyota
        System.out.println("\n===== DEVOLUCIÓN DEL TOYOTA =====");
        empresa.devolverVehiculo("AA123BB");


        // 18. Intentar devolver nuevamente el Toyota
        System.out.println("\n===== SEGUNDA DEVOLUCIÓN DEL TOYOTA =====");
        empresa.devolverVehiculo("AA123BB");


        // 19. Intentar devolver un vehículo inexistente
        System.out.println("\n===== DEVOLUCIÓN INEXISTENTE =====");
        empresa.devolverVehiculo("ZZ999ZZ");


        // 20. Mostrar vehículos disponibles al final
        System.out.println("\n===== VEHÍCULOS DISPONIBLES AL FINAL =====");
        empresa.mostrarVehiculosDisponibles();


        // 21. Calcular ingresos totales
        double ingresosTotales = empresa.calcularIngresosTotales(2);

        System.out.println("\n===== INGRESOS TOTALES =====");
        System.out.printf("Total obtenido: $%.2f%n", ingresosTotales);
    }
}