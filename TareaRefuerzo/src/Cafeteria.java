import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Cafeteria implements CrudPedido {

    private String nombreCafeteria;

    HashSet<Cliente> clientes = new HashSet<>();

    Map<String, Double> mapaPedidos = new HashMap<>();

    public Cafeteria(String nombreCafeteria) {
        this.nombreCafeteria = nombreCafeteria;
    }

    public void registrarCliente(Cliente cliente) {

        if (clientes.add(cliente)) {
            System.out.println("Cliente registrado correctamente.");
        } else {
            System.out.println("Error: Cliente duplicado.");
        }
    }

    public void mostrarClientes() {

        if (clientes.isEmpty()) {
            System.out.println("No existen clientes.");
            return;
        }

        for (Cliente c : clientes) {
            System.out.println("--------------------");
            System.out.println(c);
        }
    }

    public Cliente buscarCliente(String correo) {

        for (Cliente c : clientes) {

            if (c.getCorreo().equalsIgnoreCase(correo)) {
                return c;
            }
        }

        return null;
    }

    public void mostrarPedidos() {

        if (mapaPedidos.isEmpty()) {
            System.out.println("No existen pedidos.");
            return;
        }

        for (Map.Entry<String, Double> pedido : mapaPedidos.entrySet()) {

            System.out.println(
                    pedido.getKey() + " -> $" + pedido.getValue());
        }
    }

    @Override
    public void registrarPedido(String correo, double consumo) {

        Cliente cliente = buscarCliente(correo);

        if (cliente == null) {
            System.out.println("Cliente no existe.");
            return;
        }

        if (consumo <= 0) {
            System.out.println("El consumo debe ser mayor que cero.");
            return;
        }

        mapaPedidos.put(correo, consumo);

        System.out.println("Pedido registrado.");
    }

    @Override
    public void actualizarPedido(String correo, double nuevoConsumo) {

        if (!mapaPedidos.containsKey(correo)) {
            System.out.println("Pedido inexistente.");
            return;
        }

        if (nuevoConsumo <= 0) {
            System.out.println("Consumo inválido.");
            return;
        }

        mapaPedidos.put(correo, nuevoConsumo);

        System.out.println("Pedido actualizado.");
    }

    @Override
    public void eliminarPedido(String correo) {

        if (!mapaPedidos.containsKey(correo)) {
            System.out.println("Pedido inexistente.");
            return;
        }

        mapaPedidos.remove(correo);

        System.out.println("Pedido eliminado.");
    }

    @Override
    public void promedioConsumo() {

        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }

        double suma = 0;

        for (double valor : mapaPedidos.values()) {
            suma += valor;
        }

        double promedio = suma / mapaPedidos.size();

        System.out.println("Promedio de consumo: $" + promedio);
    }

    @Override
    public void mejorCliente() {

        if (mapaPedidos.isEmpty()) {
            System.out.println("No hay datos disponibles.");
            return;
        }

        String correoMayor = "";
        double mayor = 0;

        for (Map.Entry<String, Double> pedido : mapaPedidos.entrySet()) {

            if (pedido.getValue() > mayor) {

                mayor = pedido.getValue();
                correoMayor = pedido.getKey();
            }
        }

        Cliente cliente = buscarCliente(correoMayor);

        System.out.println("\n===== MEJOR CLIENTE =====");

        if (cliente != null) {
            System.out.println(cliente.getNombre());
        }

        System.out.println("Correo: " + correoMayor);
        System.out.println("Consumo: $" + mayor);
    }
}