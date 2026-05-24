import java.time.LocalDate;

public class Biblioteca {

    public Libro consultarLibro(Libro libro, String isbn) {
        if (libro.getIsbn().equals(isbn)) {
            return libro;
        }
        return null; }


    public void consultarLibros(Libro libro1, Libro libro2, Libro libro3) {
        libro1.mostrarInfo();
        System.out.println("---------------");

        libro2.mostrarInfo();
        System.out.println("-------------");

        libro3.mostrarInfo();
    }


    public void prestarLibro(Libro libro, String isbn) {
        if (libro.getIsbn().equals(isbn)) {

            if (libro.esDisponible()) {
                libro.cambiarDisponibilidad(false);

                System.out.println("Libro prestado");

            } else {

                System.out.println("Libro no disponible.");
            }
        }
    }


    public void devolverLibro(Libro libro, String isbn, LocalDate fecha) {

        if (libro.getIsbn().equals(isbn)) {

            libro.cambiarDisponibilidad(true);
            System.out.println("Libro devuelto");

            if (fecha.isBefore(LocalDate.now())) {
                aplicarMulta();
            }
        }
    }


    public void aplicarMulta() {

        System.out.println(" Multa por retraso");
    }
}