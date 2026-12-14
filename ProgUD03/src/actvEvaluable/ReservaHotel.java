package actvEvaluable;

import java.time.LocalDate;

public class ReservaHotel {
	private String localizador;
	private Huesped huesped;
	private LocalDate fechaEntrada;
	private Integer noches;
	public static final Double PRECIO_BASE = 80.0;
	public static final Double TASA_TURISTICA = 2.50;
	public ReservaHotel() {
		
	}
	public ReservaHotel(String localizador, Huesped huesped, LocalDate fechaEntrada, Integer noches) {
		setLocalizador(localizador);
		setHuesped(huesped);
		setFechaEntrada(fechaEntrada);
		setNoches(noches);
	}
	
	public String getLocalizador() {
		return localizador;
	}
	public void setLocalizador(String localizador) {
		if(localizador == null) {
			throw new IllegalArgumentException("El localizador no puede ser null.");
		}
		if(localizador.trim().length() != 8) {
			throw new IllegalArgumentException("El localizador no tiene los suficienetes caracteres.");
		}
		if(!localizador.startsWith("RES-")) {
			throw new IllegalArgumentException("El localizador debe de comenzar con RES-");
		}
		Integer numeroLoc = 0;
		try {
			numeroLoc = Integer.valueOf(localizador.substring(4, 8));
		}
		catch(NumberFormatException ex) {
			throw new IllegalArgumentException("El localizador debe acabar en 4 dígitos. ");
		}
		
		if(localizador == null || !localizador.startsWith("RES-") || numeroLoc < 2025) {
			throw new IllegalArgumentException("El localizador no puede ser nulo, debe comenzar "
					+ "por RES- y acabar en un número mayor o igual a 2026. ");
		}
		this.localizador = localizador;
	}
	
	public Huesped getHuesped() {
		return huesped;
	}
	public void setHuesped(Huesped huesped) {
		if(huesped == null) {
			throw new IllegalArgumentException("El huesped no puede ser null.");
		}
		this.huesped = huesped;
	}
	
	
	public LocalDate getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(LocalDate fechaEntrada) {
		if(fechaEntrada == null) {
			throw new IllegalArgumentException("La fecha no puede ser null.");
		}
		if(fechaEntrada.isBefore(LocalDate.now())) {
			throw new IllegalArgumentException("La fecha no puede ser anterior a la actual.");
		}
		this.fechaEntrada = fechaEntrada;
	}
	
	
	public Integer getNoches() {
		return noches;
	}
	public void setNoches(Integer noches) {
		if(noches<1||noches>30) {
			throw new IllegalArgumentException("El numero de noches no es valido.");
		}
		this.noches = noches;
	}
	
	public LocalDate getFechaSalida() {
		LocalDate fechaSalida;
		fechaSalida=getFechaEntrada();
		fechaSalida.plusDays(getNoches());
		return fechaSalida;
	}
	public Double calcularImporteTotal() {
		Double costeBase=0.0;
		Categoria categoria= getHuesped().getCategoria();
		costeBase=noches*(PRECIO_BASE+TASA_TURISTICA);
		if(categoria==Categoria.GOLD) {
			costeBase *= 0.9;
		}
		if(categoria==Categoria.PLATINUM) {
			costeBase *= 0.8;
		}
		if(getHuesped().getCodigoCliente().endsWith("PT") && costeBase>50.0) {
			costeBase -= 5.00;
		}
		
		return costeBase;
	}
	
	
	
	
}