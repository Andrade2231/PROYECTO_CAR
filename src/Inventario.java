import java.util.Arrays;
import java.util.Comparator;

public class Inventario {
    private Vehiculo[] vehiculos;
    private int cantidad;

    public Inventario(int capacidad) {
        vehiculos = new Vehiculo[capacidad];
        cantidad = 0;
    }

    public void agregarVehiculo(Vehiculo v) {
        if (cantidad < vehiculos.length) {
            vehiculos[cantidad++] = v;
        } else {
            System.out.println("Inventario lleno, no se puede agregar " + v.getPlaca());
        }
    }

    public Vehiculo buscarPorPlaca(String placa) {
        for (int i = 0; i < cantidad; i++) {
            if (vehiculos[i].getPlaca().equalsIgnoreCase(placa)) {
                return vehiculos[i];
            }
        }
        return null;
    }

    public void ordenarPorAutonomia() {
        // Ordena solo el segmento con datos usando Comparator
        Arrays.sort(vehiculos, 0, cantidad, Comparator.comparingInt(Vehiculo::getAutonomia));
    }

    public void mostrarInventario() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println(vehiculos[i]);
        }
    }
}