package ej1bol2;

public class TarjetaCredito {
	
	public static final double INTERES_MENSUAL_APLAZADO=0.015;
	private String numeroTarjeta;
	private String cvv;
	private RedTarjeta red;
	private Double limiteCredito;
	private Double saldoDispuesto;
	private Titular titular;
	
	public TarjetaCredito() {
		
	}
	
	public TarjetaCredito(String numeroTarjeta,String cvv, RedTarjeta red, Double limiteCredito,Titular titular) {
		setNumeroTarjeta(numeroTarjeta);
		setCvv(cvv);
		setRed(red);
		setLimiteCredito(limiteCredito);
		setTitular(titular);
		this.saldoDispuesto = 0.0;
	}
	public String getNumeroTarjeta() {
		return this.numeroTarjeta;
	}
	public void setNumeroTarjeta(String numeroTarjeta) {
		if(numeroTarjeta.length()!=16) {
			throw new IllegalArgumentException("Debe tener exactamente 16 carácteres numéricos");
		}
	}
	
	
	public String getCvv() {
		return this.cvv;
	}
	public void setCvv(String cvv) {
		if(cvv.length()!=3) {
			throw new IllegalArgumentException("Debe tener exactamente 3 caracteres numéricos");
		}
	}
	
	public RedTarjeta getred() {
		return this.red;
	}
	public void setRed(RedTarjeta red) {
		this.red = red.valueOf(red);
	}
	
	public Titular getTitular() {
		return this.titular;
	}
	public void setTitular(Titular titular) {
		if(titular==null) {
			throw new IllegalArgumentException("Este campo no puede ser nulo");
		}
	}
	
	public Double getlimiteCredito() {
		return this.limiteCredito;
	}
	public void setLimiteCredito(Double limiteCredito) {
		if(limiteCredito<500.0||limiteCredito>10000.0) {
			throw new IllegalArgumentException("El crédito debe estar entre 500.0 y 10000.0");
		}
	}
}
