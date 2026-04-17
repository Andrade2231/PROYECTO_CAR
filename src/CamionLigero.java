public class CamionLigero extends Vehiculo {
    public CamionLigero(String placa, String modelo, int autonomia) {
        super(placa, modelo, autonomia);
    }

    @Override
    public String getTipo() {
        return "Camión Ligero";
    }
}