package ejITV;

import java.time.LocalDate;

public class RevisionITV {
	
	public static final Double TARIFA_BASE=45.06;
	public static final Double RECARGO_EMISIONES=12.00;
	public static final Double DESCUENTO_ELECTRICO=0.25;
	
	private String codigoInforme;
	private Vehiculo vehiculo;
	private LocalDate fechaInspeccion;
	private Boolean favorable;
	
	public RevisionITV() {
		
	}
	public RevisionITV(String codigoInforme,Vehiculo vehiculo,LocalDate fechaInspeccion,Boolean Favorable) {
		setCodigoInforme(codigoInforme);
		setVehiculo(vehiculo);
		setFechaInspeccion(fechaInspeccion);
		setFavorable(favorable);
	}
	public String getCodigoInforme() {
		return codigoInforme;
	}
	public void setCodigoInforme(String codigoInforme) {
		if(codigoInforme==null||codigoInforme.isEmpty()) {
			throw new IllegalArgumentException("No puede ser nulo ni estar vacío");
		}
		if(codigoInforme.trim().toUpperCase().length() !=9) {
			throw new IllegalArgumentException("Debe tener 9 caracteres");
		}
		if(!codigoInforme.trim().toUpperCase().startsWith("ITV-")||!codigoInforme.trim().toUpperCase().endsWith("-OK")||!codigoInforme.trim().toUpperCase().endsWith("-KO")) {
			throw new IllegalArgumentException(" Debe empezar por \"ITV-\" y terminar en \"-OK\" o \"-KO\" ");
		}
		this.codigoInforme=codigoInforme;
	}
	public Vehiculo getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(Vehiculo vehiculo) {
		if(vehiculo==null) {
			throw new IllegalArgumentException("No puede ser nulo");
		}
		this.vehiculo=vehiculo;
	}
	public LocalDate getfechaInspeccion() {
		return fechaInspeccion;
	}
	public void setFechaInspeccion(LocalDate FechaInspeccion) {
		if(fechaInspeccion==null||fechaInspeccion.isAfter(LocalDate.now())||fechaInspeccion.isBefore(this.getVehiculo().getFechaMatriculacion())) {
			throw new IllegalArgumentException("No puede ser nula ni posterior a la fecha de hoy ni anterior a la fecha de matriculación del vehículo asociado");
		}
		this.fechaInspeccion=fechaInspeccion;
	}
	public Boolean getFavorable() {
		return favorable;
	}
	public void setFavorable(Boolean Favorable) {
		if(favorable==null) {
			throw new IllegalArgumentException("No puede ser nulo");
		}
		this.favorable=favorable;
	}
	
	public Double calcularCosteInspeccion() {
		
	}
	public LocalDate calcularProximaITV() {
		
	}



}
