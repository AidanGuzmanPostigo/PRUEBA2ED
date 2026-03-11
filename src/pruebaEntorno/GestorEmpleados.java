package pruebaEntorno;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GestorEmpleados {
	private Plantilla plantilla;
	private IEntradaSalida consola;
	
	public GestorEmpleados(Plantilla plantilla, IEntradaSalida consola) {
		this.plantilla = plantilla;
		this.consola = consola;
	}
	
	public void ejecutar() {
		int option = 0;
		do {
			consola.mostrarMenu();
			option = consola.leerEntero("Opción:");
			switch (option) {
			case 1 -> contratarEmpleado();
			case 2 -> listarTodos();
			case 3 -> listarPorFiltro();
			case 4 -> consola.imprimirLinea("Saliendo...");
			default -> consola.imprimirLinea(String.format("%sHas introducido una opción que no existe%s","\u001B[31m","\u001B[0m"));
			}
		} while (option !=4);
	}
	
	private void contratarEmpleado() {
		Empleado empleado;
		Comercial comercial;
		String tipoEmpleado = "", nombre = "", apellidos = "", dni="";
		double sueldoBase = 0;
		do {
			tipoEmpleado = consola.leerTexto("Introduce el tipo de empleado (tecnico (sin tilde) o comercial).").toLowerCase();
			if (!tipoEmpleado.equals("tecnico") && !tipoEmpleado.equals("comercial")) {
				consola.imprimirLinea(String.format("%sNo has introducido una opción existente.%s", "\u001B[31m","\u001B[0m"));
			}
		}while (!tipoEmpleado.equals("tecnico") && !tipoEmpleado.equals("comercial"));
		dni = consola.leerTexto("Introduce el dni");
		nombre = consola.leerTexto("Introduce el nombre");
		apellidos = consola.leerTexto("Introduce los apellidos");
		sueldoBase = consola.leerImporte("Introduce el sueldo base");
		if (tipoEmpleado.equals("tecnico")) {
			empleado = new Tecnico(dni,nombre,apellidos,sueldoBase,consola.leerEntero("Introduce la categoría"));
			plantilla.agregarEmpleado(empleado);
		} else {
			comercial = new Comercial(dni,nombre,apellidos,sueldoBase);
			comercial.setVentas(consola.leerImporte("Introduce las ventas"));
			plantilla.agregarEmpleado(comercial);
		}
		consola.imprimirLinea("");
	}
	
	private void listarTodos() {
		listarEmpleados(plantilla.getEmpleadosPorNombre(""));
	}
	
	private void listarPorFiltro() {
		String s = consola.leerTexto("Introduce el filtro");
		listarEmpleados(plantilla.getEmpleadosPorNombre(s));
	}
	
	private void listarEmpleados(List<Empleado> empleados) {
		ordenarPorNombre(empleados);
		for (int i = 0; i<empleados.size();i++){
			consola.imprimirLinea(String.format("%d - %s %s: %.2f €",i+1, empleados.get(i).getNombre(), empleados.get(i).getApellidos(), empleados.get(i).getSueldo()));
		}
		consola.imprimirLinea("");
	}
	
	private void ordenarPorNombre(List<Empleado> empleados) {
		Collections.sort(empleados, Comparator.comparing(Empleado::getNombre));
	}
}