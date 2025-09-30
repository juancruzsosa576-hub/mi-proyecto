public class App {
    public static void main(String[] args) {
        Materia mate = new Materia("Matemática", 6);
        Materia prog = new Materia("Programación", 8);

        Estudiante juan = new Estudiante("Juan", 20);
        Estudiante maria = new Estudiante("María", 22);

        Carrera sistemas = new Carrera("Ingeniería en Sistemas");
        sistemas.agregarMateria(mate);
        sistemas.agregarMateria(prog);
        sistemas.agregarEstudiante(juan);
        sistemas.agregarEstudiante(maria);

        System.out.println(sistemas);
    }
}
