package ejITV;

import java.time.LocalDate;

public class Vehiculo {
	
	private String matricula;
	private Combustible combustible;
	private LocalDate fechaMatriculacion;
	private Integer kilometros;
	
	public Vehiculo() {
	}
	
	public Vehiculo (String matricula,String combustible, LocalDate fechaMatriculacion,Integer kilometros) {
		setMatricula(matricula);
		setCombustible(combustible);
		setFechaMatriculacion(fechaMatriculacion);
		setKilometros(kilometros);
	}
	public String getMatricula() {
		return matricula;
	}
	public void setMatricula(String matricula) {
		if(!validarMatricula(matricula)) {
			throw new IllegalArgumentException("La matrícula no es válida");
		}
		this.matricula=matricula;
	}
	
	private Boolean validarMatricula(String matricula) {
		if(matricula==null||matricula.isBlank()) {
			throw new IllegalArgumentException("No puede ser nula ni tener espacios en blanco");

		}
		if(matricula.trim().toUpperCase().length()!=8){
			throw new IllegalArgumentException("Debe cumplir el formato \"1234-ABC\"");
		}
		if(!matricula.trim().toUpperCase().substring(4,5).equals("-")) {
			throw new IllegalArgumentException("Debe cumplir el formato \"1234-ABC\"");
		}
		try {
		int numero = Integer.parseInt(matricula.trim().toUpperCase().substring(0,4));
		}
		catch(NumberFormatException ex) {
			throw new IllegalArgumentException("Debe empezar por 4 dígitos");
		}
		return true;
	}
	public Combustible getCombustible() {
		return combustible;
	}
	public void setCombustible(String combustible) {
		this.combustible=Combustible.valueOf(combustible);
	}

	public LocalDate getFechaMatriculacion() {
		return fechaMatriculacion;
	}
	public void setFechaMatriculacion(LocalDate fechaMatriculacion) {
		if(fechaMatriculacion==null||fechaMatriculacion.isAfter(LocalDate.now())) {
			throw new IllegalArgumentException("No puede ser nula ni posterior a la fecha actual");
		}
		this.fechaMatriculacion=fechaMatriculacion;
	}
	public Integer getKilometros() {
		return kilometros;
	}
	public void setKilometros(Integer kilometros) {
		if(kilometros==null||kilometros<0) {
			throw new IllegalArgumentException("No pueden ser nulo ni menor que 0");
		}
		this.kilometros=kilometros;
	}
	
}
