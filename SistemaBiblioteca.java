import java.time.LocalDate;
import java.util.Scanner;

public class SistemaBiblioteca {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            Biblioteca biblioteca = new Biblioteca();

            Libro libro1 = new Libro("1", "Principito");
            Libro libro2 = new Libro("2", "It 2");
            Libro libro3 = new Libro("2", "Sherk");

            int opcion;

            while (true) {

                System.out.println("--- BIBLIOTECA --");
                System.out.println("1  Consultar libros");
                System.out.println("2  Prestar libro");
                System.out.println("3 Devolver libro");
                System.out.println("4 Salir");

                opcion = sc.nextInt();
                sc.nextLine();

                switch (opcion) {

                    case 1:

                        biblioteca.consultarLibros(libro1, libro2, libro3);

                        break;

                    case 2:

                        System.out.print("ISBN : ");
                        String isbnPrestamo = sc.nextLine();

                        biblioteca.prestarLibro(libro1, isbnPrestamo);
                        biblioteca.prestarLibro(libro2, isbnPrestamo);
                        biblioteca.prestarLibro(libro3, isbnPrestamo);

                        break;

                    case 3:

                        System.out.print("ISBN: ");
                        String isbnDev = sc.nextLine();

                        System.out.print("Fecha limite : ");
                        String fechaTexto = sc.nextLine();

                        LocalDate fecha = LocalDate.parse(fechaTexto);

                        biblioteca.devolverLibro(libro1, isbnDev, fecha);
                        biblioteca.devolverLibro(libro2, isbnDev, fecha);
                        biblioteca.devolverLibro(libro3, isbnDev, fecha);

                        break;

                    case 4:

                        System.out.println("...");
                        return;
                }
            }
        }
    }