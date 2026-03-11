package pruebaEntorno;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Consola implements IEntradaSalida{
	private Scanner sc;
	
	public Consola() {
		sc = new Scanner(System.in);
	}
	
	public void imprimir(String texto) {
		System.out.print(texto);
	}
	
	public void imprimirLinea(String texto) {
		System.out.println(texto);
	}
	
	public String leerTexto(String mensaje) {
		String value = "";
		imprimirLinea(mensaje);
		value = sc.nextLine();
		return value;
	}
	
	public int leerEntero(String mensaje) {
		int value=0;
		boolean error;
		imprimirLinea(mensaje);
		do {
			try {
				value = sc.nextInt();
				error = false;
			} catch (InputMismatchException e) {
				imprimirLinea(String.format("%sEl valor del integer debe ser de tipo númerico entero y comprendido entre el rango %d - %d.%s", "\u001B[31m", Integer.MIN_VALUE, Integer.MAX_VALUE, "\u001B[0m"));
				error = true;
			} finally {
				sc.nextLine();
			}
		} while (error);
		return value;
	}
	
	public double leerImporte(String mensaje) {
		imprimirLinea(mensaje);
		double result = 0;
		String value = sc.nextLine(), aux2 = "",aux3;
		if (value.replace(0, 0))
	}
	
	public void mostrarMenu() {
		imprimirLinea(String.format("1 - Contratar empleado\n2 - Listar todos los empleados\n3 - Listar empleados con filtro\n4 - Salir"));
	}
	
	public void limpiarPantalla() {
		for (int i = 1;i<=50;i++) {
			imprimirLinea("");
		}
	}
	
	public void pausa() {
		
	}
	
}