public class Main {
    public static void main(String[] args) {
        EmpleadoDAO dao = new EmpleadoDAO();

        dao.insertar(new Empleado("Ana Garcia", "Recursos Humanos"));
        dao.modificar(new Empleado(1, "Ana Garcia", "Finanzas"));

        for (Empleado empleado : dao.consultarTodos()) {
            System.out.println(empleado);
        }

        dao.eliminar(1);
    }
}
