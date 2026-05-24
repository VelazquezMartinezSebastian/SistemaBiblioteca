public class Libro {

    private String isbn;
    private String nombre;
    private boolean disponible;

    public Libro(String isbn, String nombre) {

        this.isbn = isbn;
        this.nombre = nombre;
        this.disponible = true;
    }

    public void cambiarDisponibilidad(boolean disponibilidad) {
        disponible = disponibilidad;
    }

    public boolean esDisponible() {
        return disponible;
    }

    public void mostrarInfo() {
        System.out.println("ISBN:  " + isbn);
        System.out.println("Nombre :  " + nombre);
        System.out.println("Disponible : " + disponible);
    }

    public String getIsbn() {
        return isbn;
    }
}