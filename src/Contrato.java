import java.util.List;

public class Contrato {
    private String cliente;
    private Vehiculo vehiculo;
    private String plan;          // "diario", "semanal", "mensual"
    private int duracionDias;
    private List<String> accesorios;
    private double costoTotal;

    // El constructor es accesible solo desde el paquete (o desde el Builder)
    Contrato(String cliente, Vehiculo vehiculo, String plan, int duracionDias, List<String> accesorios) {
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.plan = plan;
        this.duracionDias = duracionDias;
        this.accesorios = accesorios;
        this.costoTotal = calcularCosto();
    }

    private double calcularCosto() {
        double base = 0;
        switch (plan.toLowerCase()) {
            case "diario": base = 50; break;
            case "semanal": base = 300; break;
            case "mensual": base = 1000; break;
        }
        double costo = base * duracionDias;
        // Descuento por duración > 30 días
        if (duracionDias > 30) {
            costo *= 0.9;
        }
        // Costo de accesorios
        for (String acc : accesorios) {
            switch (acc) {
                case "GPS": costo += 5 * duracionDias; break;
                case "Seguro": costo += 10 * duracionDias; break;
                case "Cargador": costo += 3 * duracionDias; break;
            }
        }
        return costo;
    }

    @Override
    public String toString() {
        return "Contrato [cliente=" + cliente + ", vehiculo=" + vehiculo.getPlaca() +
                ", plan=" + plan + ", duracion=" + duracionDias + " días, accesorios=" + accesorios +
                ", costoTotal=$" + costoTotal + "]";
    }
}