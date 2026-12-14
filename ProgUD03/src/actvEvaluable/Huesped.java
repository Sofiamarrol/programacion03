package actvEvaluable;

public class Huesped {
	private String codigoCliente;
	private String nombreCompleto;
	private String email;
	private Categoria categoria;
	
	public Huesped() {
		
	}
	public Huesped(String codigoCliente,String nombreCompleto,String email,String categoria) {
		setCodigoCliente(codigoCliente);
		setNombreCompleto(nombreCompleto);
		setEmail(email);
		setCategoria(categoria);
	}
	
	public String getCodigoCliente() {
		return codigoCliente;
	}
	public void setCodigoCliente(String codigoCliente) {
		if(codigoCliente==null) {
			throw new IllegalArgumentException("No puede ser nulo");
		}
		if(codigoCliente.trim().toUpperCase().length()!=8 || !codigoCliente.trim().toUpperCase().startsWith("CLI-")) {
			throw new IllegalArgumentException("Debe tener 8 caracteres y empezar por CLI-");
		}
		if(!codigoCliente.trim().toUpperCase().endsWith("ES")&& !codigoCliente.trim().toUpperCase().endsWith("PT")) {
			throw new IllegalArgumentException("Debe terminar en  \"ES\" o \"PT\" ");
		}
		this.codigoCliente=codigoCliente.toUpperCase();
	}
	
	
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setNombreCompleto(String nombreCompleto) {
		if(nombreCompleto==null||nombreCompleto.isBlank()) {
			throw new IllegalArgumentException("No puede ser nulo ni estar en blanco");
		}
		if(!nombreCompleto.contains(" ")) {
			throw new IllegalArgumentException("Debe contener al menos un espacio en blanco");
		}
		this.nombreCompleto=nombreCompleto.trim();
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		if(email==null||email.isEmpty()) {
			throw new IllegalArgumentException("No puede ser nulo ni estar vacío");
		}
		if(!email.trim().toLowerCase().contains("@")) {
			throw new IllegalArgumentException("Debe contener @");
		}
		if(!email.trim().toLowerCase().endsWith(".com")&&!email.trim().toLowerCase().endsWith(".es")) {
			throw new IllegalArgumentException("Debe acabar en .com o .es");
		}
		this.email=email;
	}
	
	public Categoria getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria=Categoria.valueOf(categoria.toUpperCase());
	}
}
