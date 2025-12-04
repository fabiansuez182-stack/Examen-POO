package ExamenPOO;

public class Bebida extends ItemMenu {
    private int volumenML;

    public Bebida(String id, String nombre, double precio, int volumenML) {
        super(id, nombre, precio);
        this.volumenML = volumenML;
    }

    public int getVolumenML() {
        return volumenML;
    }

    public void setVolumenML(int volumenML) {
        this.volumenML = volumenML;
    }

    @Override
    public String obtenerDetalles() {
        String mostrarDatos = super.obtenerDetalles() + " / Volumen: " + volumenML + " ml";
        return mostrarDatos;
    }
}