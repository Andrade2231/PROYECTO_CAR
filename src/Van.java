public class Van extends Vehiculo {
    public Van(String placa, String modelo, int autonomia) {
        super(placa, modelo, autonomia);
    }

    @Override
    public String getTipo() {
        return "Van";
    }
}