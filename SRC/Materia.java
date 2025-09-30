public class Materia {
    private String nombre;
    private int creditos;

    public Materia(String nombre, int creditos) {
        setNombre(nombre);
        setCreditos(creditos);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.trim().isEmpty()) {
            this.nombre = nombre;
        } else {
            throw new IllegalArgumentException("El nombre de la materia no puede estar vacío.");
        }
    }

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        if (creditos > 0) {
            this.creditos = creditos;
        } else {
            throw new IllegalArgumentException("Los créditos deben ser mayores a 0.");
        }
    }

    @Override
    public String toString() {
        return "Materia: " + nombre + " (Créditos: " + creditos + ")";
    }
}
