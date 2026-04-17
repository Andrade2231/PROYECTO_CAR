public class EjecutarTaller {
    public static void main(String[] args) {
        // ------------------- Escenario 1: Inventario -------------------
        System.out.println("=== INVENTARIO DE VEHÍCULOS ===");
        Inventario inventario = new Inventario(5);

        Vehiculo auto1 = VehiculoFactory.crearVehiculo("AUTO", "ABC123", "Tesla Model 3", 500);
        Vehiculo van1 = VehiculoFactory.crearVehiculo("VAN", "VAN001", "Mercedes Sprinter", 400);
        Vehiculo camion1 = VehiculoFactory.crearVehiculo("CAMION", "CAM999", "Volvo FL", 350);
        Vehiculo auto2 = VehiculoFactory.crearVehiculo("AUTO", "XYZ789", "Nissan Leaf", 300);

        inventario.agregarVehiculo(auto1);
        inventario.agregarVehiculo(van1);
        inventario.agregarVehiculo(camion1);
        inventario.agregarVehiculo(auto2);

        System.out.println("Inventario original:");
        inventario.mostrarInventario();

        inventario.ordenarPorAutonomia();
        System.out.println("\nInventario ordenado por autonomía (menor a mayor):");
        inventario.mostrarInventario();

        System.out.println("\nBúsqueda de vehículo con placa 'VAN001':");
        Vehiculo buscado = inventario.buscarPorPlaca("VAN001");
        System.out.println(buscado != null ? buscado : "No encontrado");

        // ------------------- Escenario 2: Contratos con Builder -------------------
        System.out.println("\n=== CONSTRUCCIÓN DE CONTRATOS ===");

        ContratoBuilder builder = new ContratoBuilder();
        
        Contrato contrato1 = builder
                .setCliente("Juan Pérez")
                .setVehiculo(auto1)
                .setPlan("mensual")
                .setDuracionDias(45)
                .addAccesorio("GPS")
                .addAccesorio("Seguro")
                .build();

        // Limpiamos el builder para un nuevo contrato (o creamos otra instancia)
        ContratoBuilder builder2 = new ContratoBuilder();
        Contrato contrato2 = builder2
                .setCliente("María Gómez")
                .setVehiculo(van1)
                .setPlan("semanal")
                .setDuracionDias(10)
                .addAccesorio("Cargador")
                .build();

        System.out.println(contrato1);
        System.out.println(contrato2);
    }
}