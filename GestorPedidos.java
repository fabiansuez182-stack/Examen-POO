package ExamenPOO;

public class GestorPedidos {
    private ItemMenu[] pedido;
    private int posicionActual;

    public GestorPedidos(int capacidad) {
        pedido = new ItemMenu[capacidad];
        posicionActual = 0;
    }

    public void agregarItem(ItemMenu item) {
        pedido[posicionActual] = item;
        posicionActual++;
    }

    public void mostrarPedidoFinal() {
        double total = 0;

        for (int i = 0; i < posicionActual; i++) {
            ItemMenu item = pedido[i];
            System.out.println((i + 1) + ". " + item.obtenerDetalles());
            total += item.getPrecio();
        }

        System.out.println("\n============================================");
        System.out.println("Precio Total del Pedido: $ " + total);
        System.out.println("============================================");
    }
}