package ExamenPOO;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("\n============================================");
        System.out.println("Sistema de Gestión de Pedidos Foodie Delivery");
        System.out.println("============================================\n");

        System.out.print("¿Cuantos artículos entre platos de comida y bebidas quiere agregar?: ");
        int cantidad = scanner.nextInt();
        GestorPedidos gestorPedidos = new GestorPedidos(cantidad);
        System.out.println("\n--------------------------------------------");

        for (int i = 0; i < cantidad; i++){
            System.out.println("\nIngresando datos del artículo # " + (i + 1));
            System.out.print("Digite 1 para Plato de Comida, Digite 2 para Bebida: ");
            int tipo = scanner.nextInt();

            System.out.print("Digite el ID: ");
            String id = scanner.nextLine();

            System.out.print("Digite el Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Digite el Precio: ");
            double precio = scanner.nextDouble();

            if (tipo == 1) {
                System.out.print("¿Es vegetariano?, digite true para Si, false para No): ");
                boolean esVegetariano = scanner.nextBoolean();

                PlatoComida nuevoPlato = new PlatoComida(id, nombre, precio, esVegetariano);
                gestorPedidos.agregarItem(nuevoPlato);

            } else if (tipo == 2) {
                System.out.print("Digite el volumen en ml: ");
                int volumen = scanner.nextInt();

                Bebida nuevaBebida = new Bebida(id, nombre, precio, volumen);
                gestorPedidos.agregarItem(nuevaBebida);
            }
        }

        gestorPedidos.mostrarPedidoFinal();
        scanner.close();
    }
}