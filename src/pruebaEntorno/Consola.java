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
		double value=0;
		boolean error;
		imprimirLinea(mensaje);
		do {
			try {
				value = sc.nextDouble();
				error = false;
			} catch (InputMismatchException e) {
				imprimirLinea(String.format("%sEl valor del double debe ser de tipo númerico decimal y comprendido entre el rango %f - %f.%s\n", "\u001B[31m", Double.MIN_VALUE, Double.MAX_VALUE, "\u001B[0m"));
				error = true;
			} finally {
				sc.nextLine();
			}
		} while (error);
		return value;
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
		imprimirLinea("Pulse una tecla (ENTER) para continuar...");
		leerTexto("");
	}
	
}