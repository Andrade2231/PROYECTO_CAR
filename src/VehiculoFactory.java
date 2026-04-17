public class VehiculoFactory {
    public static Vehiculo crearVehiculo(String tipo, String placa, String modelo, int autonomia) {
        switch (tipo.toUpperCase()) {
            case "AUTO":
                return new Auto(placa, modelo, autonomia);
            case "VAN":
                return new Van(placa, modelo, autonomia);
            case "CAMION":
                return new CamionLigero(placa, modelo, autonomia);
            default:
                throw new IllegalArgumentException("Tipo de vehículo no válido: " + tipo);
        }
    }
}