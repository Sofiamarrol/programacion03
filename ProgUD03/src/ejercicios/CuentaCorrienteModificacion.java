package ejercicios;

 class CuentaCorrienteModificacion {
	 
	 /* Modificar la visibilidad
	 de la clase CuentaCorriente para que 
	 sea visible desde clases externas y la visibilidad 
	 de sus atributos para que:
		- saldo no sea visible para otras clases
		- nombre sea público para cualquier clase
		- dni solo sea visible por clases vecinas
     Realizar un programa para comprobar la visibilidad de los atributos.*/

	 
		private String nombreTitular;
		private String dni;
		private Double saldo;
		
		public CuentaCorrienteModificacion() {
			this.saldo = 0.0;
		}
		
		public CuentaCorrienteModificacion(String dni, String nombreTitular) {
			this.dni = dni;
			this.nombreTitular = nombreTitular;
			this.saldo = 0.0;
		}
		
		public void ingresar(double ingreso) {
			this.saldo += ingreso;
		}
		
		public void retirar(double retirada) {
			this.saldo -= retirada;
		}
		
		public void mostrarInfo() {
			System.out.printf("Nombre: %s \n", this.nombreTitular);
			System.out.printf("DNI: %s \n", this.dni);
			System.out.printf("Saldo: %.2f€ \n", this.saldo);
		}
	}
