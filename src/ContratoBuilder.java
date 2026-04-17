import java.util.ArrayList;
import java.util.List;

public class ContratoBuilder {
    private String cliente;
    private Vehiculo vehiculo;
    private String plan;
    private int duracionDias;
    private List<String> accesorios = new ArrayList<>();

    public ContratoBuilder setCliente(String cliente) {
        this.cliente = cliente;
        return this;
    }

    public ContratoBuilder setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        return this;
    }

    public ContratoBuilder setPlan(String plan) {
        this.plan = plan;
        return this;
    }

    public ContratoBuilder setDuracionDias(int duracionDias) {
        this.duracionDias = duracionDias;
        return this;
    }

    public ContratoBuilder addAccesorio(String accesorio) {
        this.accesorios.add(accesorio);
        return this;
    }

    public Contrato build() {
        // Validaciones
        if (cliente == null || cliente.isEmpty()) {
            throw new IllegalStateException("El cliente es obligatorio");
        }
        if (vehiculo == null) {
            throw new IllegalStateException("El vehículo es obligatorio");
        }
        if (plan == null || (!plan.equalsIgnoreCase("diario") && !plan.equalsIgnoreCase("semanal") && !plan.equalsIgnoreCase("mensual"))) {
            throw new IllegalStateException("Plan inválido. Debe ser 'diario', 'semanal' o 'mensual'");
        }
        if (duracionDias <= 0) {
            throw new IllegalStateException("La duración debe ser mayor a 0 días");
        }
        return new Contrato(cliente, vehiculo, plan, duracionDias, accesorios);
    }
}