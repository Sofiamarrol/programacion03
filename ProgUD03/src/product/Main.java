package product;

public class Main {

	public static void main(String[] args) {
		
		EjProducto p1=new EjProducto();
		
		p1.setId(12L);
		p1.setNombre("Fanta");
		p1.setPrecio(1.50);
		p1.setStock(20);
		p1.aplicarDescuento(0.3);
		p1.vender(1);
		System.out.println(p1);
			
	}
}