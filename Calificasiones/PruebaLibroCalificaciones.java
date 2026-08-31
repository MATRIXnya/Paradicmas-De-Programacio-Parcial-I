// Importamos Scanner para poder recibir datos desde el teclado
import java.util.Scanner;

// Clase controladora que prueba el funcionamiento de LibroCalificaciones
public class PruebaLibroCalificaciones {

    // Método principal: aquí comienza la ejecución del programa
    public static void main(String[] args) {

        // Creamos un objeto Scanner para leer información del teclado
        Scanner entrada = new Scanner(System.in);

        // Creamos un objeto de la clase LibroCalificaciones
        // utilizando el constructor.
        LibroCalificaciones miLibroCalificaciones =
                new LibroCalificaciones(
                        "Programación",
                        "Profesor inicial",
                        0
                );

        // Mostramos la información inicial del objeto
        System.out.println("INFORMACIÓN INICIAL");
        miLibroCalificaciones.mostrarMensaje();

        // Pedimos al usuario el nombre del curso
        System.out.print("\nIngresa el nombre del curso: ");

        // Guardamos el texto introducido por el usuario
        String nombreCurso = entrada.nextLine();

        // Pedimos el nombre del profesor
        System.out.print("Ingresa el nombre del profesor: ");

        // Guardamos el nombre del profesor
        String nombreProfesor = entrada.nextLine();

        // Pedimos las horas del curso a la semana
        System.out.print("Ingresa las horas del curso a la semana: ");

        // Convertimos el dato introducido a un número entero
        int horas = entrada.nextInt();

        // Utilizamos los setters para modificar los atributos
        // privados del objeto.
        miLibroCalificaciones.setNombreCurso(nombreCurso);
        miLibroCalificaciones.setNombreProfesor(nombreProfesor);
        miLibroCalificaciones.setHoras(horas);

        // Mostramos nuevamente la información,
        // pero ahora con los datos introducidos por el usuario.
        System.out.println("\nINFORMACIÓN ACTUALIZADA");
        miLibroCalificaciones.mostrarMensaje();

        // Cerramos Scanner
        entrada.close();
    }
}