package pruebaEntorno;

public class Main {
	
	public static void main(String[] args) {
		Consola ci = new Consola();
		Plantilla p = new Plantilla();
		GestorEmpleados g = new GestorEmpleados(p,ci);
		g.ejecutar();
	}
	
}