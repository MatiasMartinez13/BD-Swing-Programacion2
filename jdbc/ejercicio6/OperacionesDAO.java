import java.util.ArrayList;

public interface OperacionesDAO {
    boolean insertar(Empleado empleado);

    boolean modificar(Empleado empleado);

    boolean eliminar(int id);

    ArrayList<Empleado> consultarTodos();
}
