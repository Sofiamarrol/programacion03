package ejercicios;

public class Main {

	public static void main(String[] args) {
		
		CuentaCorrienteModificacion cc1 = new CuentaCorrienteModificacion("11111111A", "Pepe");
		cc1.ingresar(56);
		cc1.mostrarInfo();
		
		cc1.retirar(23);
		cc1.mostrarInfo();

	}

}