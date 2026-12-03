package product;

public class EjProducto {

	private Long id;
	private String nombre;
	private Double precio;
	private Integer stock;
	
	public EjProducto () {
		
	}
	
	public EjProducto(Long id,String nombre,Double precio,Integer stock) {

	}
	
	public Long getId() {
		return this.id;
	}
	public void setId(Long id) {
		if(id==0 || id<=0) {
			throw new IllegalArgumentException("El id no puede ser nulo ni menor o igual que 0");
		}
		this.id=id;
	}
	public String getNombre() {
		return this.nombre;
	}
	public void setNombre(String nombre) {
		if(nombre==null||nombre.length()<2 || nombre.isEmpty()) {
			throw new IllegalArgumentException("El nombre no puede ser 0 ni tener menos de 2 caracteres");
		}
		this.nombre=nombre;
	}
	
	public Double getPrecio() {
		return this.precio;
	}
	public void setPrecio(Double precio) {
		if(precio==0||precio<=0.0) {
			throw new IllegalArgumentException("El precio no puede ser 0 ni menor o igual a 0.0");
		}
		this.precio=precio;
	}
	public Integer getStock() {
		return this.stock;
	}
	public void setStock(Integer stock) {
		if(stock!=null && stock<0) {
		throw new IllegalArgumentException("El stock no puede ser negativo");
		}
		this.stock=stock;
	}
	
	public void aplicarDescuento(Double porcentaje) {
		if(porcentaje<0.1||porcentaje>0.9||porcentaje==0) {
		throw new IllegalArgumentException("El porcentaje debe situarse entre 0.1 y 0.9");
		}
		
		this.precio=precio*(1-porcentaje);
	}
	public void vender(Integer cantidad) {
		if(cantidad==null||cantidad<=0||this.stock==null|| cantidad>this.stock) {
			throw new IllegalArgumentException("La cantidad no puede ser nula o negativa");
			}
		this.stock-=cantidad;
	}
	@Override
	public String toString() {
	    return "Producto [id=" + this.id + ", nombre=" + this.nombre + ", precio=" + this.precio + " €]";
	}

}








