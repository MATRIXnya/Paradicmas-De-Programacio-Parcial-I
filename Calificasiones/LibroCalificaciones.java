// Clase que representa un libro de calificaciones
public class LibroCalificaciones {

    // Atributos privados: solo pueden ser modificados directamente
    // dentro de esta clase.
    private String nombreCurso;
    private String nombreProfesor;
    private int horas;

    // Constructor: inicializa los valores del objeto
    // para evitar que nombreCurso y nombreProfesor comiencen como null.
    public LibroCalificaciones(String nombreCurso, String nombreProfesor, int horas) {
        this.nombreCurso = nombreCurso;
        this.nombreProfesor = nombreProfesor;
        this.horas = horas;
    }

    // Setter para modificar el nombre del curso
    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    // Setter para modificar el nombre del profesor
    public void setNombreProfesor(String nombreProfesor) {
        this.nombreProfesor = nombreProfesor;
    }

    // Setter para modificar las horas del curso
    public void setHoras(int horas) {
        this.horas = horas;
    }

    // Getter para obtener el nombre del curso
    public String getNombreCurso() {
        return nombreCurso;
    }

    // Getter para obtener el nombre del profesor
    public String getNombreProfesor() {
        return nombreProfesor;
    }

    // Getter para obtener las horas del curso
    public int getHoras() {
        return horas;
    }

    // Método funcional que muestra la información del curso
    public void mostrarMensaje() {

        // Se obtienen los valores mediante los métodos getter
        System.out.println("El nombre del curso es: " + getNombreCurso());
        System.out.println("El profesor es: " + getNombreProfesor());
        System.out.println("Y las horas a la semana son: " + getHoras());
    }
}