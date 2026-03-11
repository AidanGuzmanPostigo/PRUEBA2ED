package pruebaEntorno;

import java.util.ArrayList;
import java.util.List;

public class Plantilla {
	private List<Empleado> empleados;
	
	public Plantilla() {
		empleados = new ArrayList<>();
	}
	
	public void agregarEmpleado(Empleado empleado) {
		empleados.add(empleado);
	}
	
	public List<Empleado> getEmpleadosPorNombre(String filtroNombre){
		filtroNombre = filtroNombre.toLowerCase();
		List<Empleado> aux = new ArrayList<>();
		if (filtroNombre == "") {
			return empleados;
		} else {
			for (Empleado empleado: empleados) {
				if (empleado.getNombre().contains(filtroNombre) || empleado.getApellidos().contains(filtroNombre)) {
					aux.add(empleado);
				}
			}
		}
		return aux;
	}
}