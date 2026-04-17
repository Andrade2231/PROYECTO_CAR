public class Auto extends Vehiculo {
    public Auto(String placa, String modelo, int autonomia) {
        super(placa, modelo, autonomia);
    }

    @Override
    public String getTipo() {
        return "Auto";
    }
}