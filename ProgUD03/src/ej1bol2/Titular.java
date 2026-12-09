package ej1bol2;

public class Titular {
	private String dni;
	private String nombreCompleto;
	private Integer puntos;
	private Boolean bloqueado;
	private Integer puntosFidelidad;
	
	public Titular() {
		puntos = 0;
		bloqueado=false;
 }
 public Titular(String dni, String nombreCompleto) {
		setdni(dni);
		setNombreCompleto(nombreCompleto);
		this.puntos = 0;
		this.bloqueado = false;
	}

 public void setdni(String dni){
	 if(dni==null||dni.length()!=9) {
		 throw new IllegalArgumentException("Debe tener 9 caracteres");
	 }
	 this.dni=dni;
 }

 public void setNombreCompleto(String nombreCompleto) {
	 if(nombreCompleto==null||nombreCompleto.length()<5||!nombreCompleto.contains(" ")) {
		 throw new IllegalArgumentException("El nombre completo debe tener al menos 5 caracteres y un espacio");
	 }
	 this.nombreCompleto=nombreCompleto;
 }
 public Boolean getBloqueado() {
	    return this.bloqueado;
	}
	public Integer getPuntosFidelidad() {
	    return this.puntos;
	}
	
	public void sumarPuntos(Integer puntos) {
		if(puntos==null||puntos<=0||bloqueado!=false) {
			throw new IllegalArgumentException("suma puntos si puntos > 0 y el titular no está bloqueado.");
		}if(this.bloqueado) {
			throw new IllegalArgumentException("suma puntos si puntos > 0 y el titular no está bloqueado.");
		}
		this.puntosFidelidad = this.puntos + puntos;
	}
		public void canjearPuntos(Integer puntos) {
			if(puntos<this.puntosFidelidad) {
				throw new IllegalArgumentException("los descuenta si tienes puntos suficientes.");
			}			
			this.puntosFidelidad = this.puntos - puntos;
	}
		private Boolean validarDni(String dni) {
			if(dni.length()!=9) {
				throw new IllegalArgumentException("Debe tener 9 caracteres");
			}
			boolean valido = false;
			
			Integer dniInt = Integer.valueOf(dni.substring(0,8));
			String letra = dni.substring(8,9);
			
			switch(dniInt % 23) {
			case 0 -> valido = letra.equalsIgnoreCase("T");
			case 1 -> valido = letra.equalsIgnoreCase("R");
			case 2 -> valido = letra.equalsIgnoreCase("W");
			case 3 -> valido = letra.equalsIgnoreCase("A");
			case 4 -> valido = letra.equalsIgnoreCase( "G");
			case 5 -> valido = letra.equalsIgnoreCase( "M");
			case 6 -> valido = letra.equalsIgnoreCase( "Y");
			case 7 -> valido = letra.equalsIgnoreCase( "F");
			case 8 -> valido = letra.equalsIgnoreCase( "P");
			case 9 -> valido = letra.equalsIgnoreCase( "D");
			case 10 -> valido = letra.equalsIgnoreCase( "X");
			case 11 -> valido = letra.equalsIgnoreCase( "B");
			case 12 -> valido = letra.equalsIgnoreCase( "N");
			case 13 -> valido = letra.equalsIgnoreCase( "J");
			case 14 -> valido = letra.equalsIgnoreCase( "Z");
			case 15 -> valido = letra.equalsIgnoreCase( "S");
			case 16 -> valido = letra.equalsIgnoreCase( "U");
			case 17 -> valido = letra.equalsIgnoreCase( "V");
			case 18 -> valido = letra.equalsIgnoreCase( "H");
			case 19 -> valido = letra.equalsIgnoreCase( "L");
			case 20 -> valido = letra.equalsIgnoreCase("C");
			case 21 -> valido = letra.equalsIgnoreCase( "K");
			case 22 -> valido = letra.equalsIgnoreCase( "E");
			default -> System.out.println("Error. Esto no puede suceder nunca. ");
		}
			return valido;
		}
}


