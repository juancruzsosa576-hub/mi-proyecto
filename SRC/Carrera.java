import java.util.ArrayList;

public class Carrera {
    private String nombre;
    private ArrayList<Materia> materias;
    private ArrayList<Estudiante> estudiantes;

    public Carrera(String nombre) {
        setNombre(nombre);
        this.materias = new ArrayList<>();
        this.estudiantes = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("El nombre de la carrera no puede estar vacío.");
        }
    }

    public void agregarMateria(Materia materia) {
        if (materia != null) {
            materias.add(materia);
        }
    }

    public void agregarEstudiante(Estudiante estudiante) {
        if (estudiante != null) {
            estudiantes.add(estudiante);
        }
    }

    @Override
    public String toString() {
        return "Carrera: " + nombre + "\nMaterias: " + materias + "\nEstudiantes: " + estudiantes;
    }
}
