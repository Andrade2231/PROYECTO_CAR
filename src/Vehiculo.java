public abstract class Vehiculo {
    protected String placa;
    protected String modelo;
    protected int autonomia; // en km

    public Vehiculo(String placa, String modelo, int autonomia) {
        this.placa = placa;
        this.modelo = modelo;
        this.autonomia = autonomia;
    }

    public String getPlaca() {
        return placa;
    }

    public int getAutonomia() {
        return autonomia;
    }

    public abstract String getTipo();

    @Override
    public String toString() {
        return getTipo() + " [placa=" + placa + ", modelo=" + modelo + ", autonomia=" + autonomia + " km]";
    }
}