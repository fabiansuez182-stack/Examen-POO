package ExamenPOO;

public class ItemMenu {
    private String id;
    private String nombre;
    private double precio;

    public ItemMenu(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.setPrecio(precio);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("ERROR: El precio no puede ser negativo. Se asigna $ 0 !!!");
            this.precio = 0;
        }
    }

    public String obtenerDetalles() {
        String mostrarDatos = "ID: " + id + " / Nombre: " + nombre + " / Precio: $ " + precio;
        return mostrarDatos;
    }
}