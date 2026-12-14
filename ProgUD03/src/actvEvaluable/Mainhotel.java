package actvEvaluable;

import java.time.LocalDate;

public class Mainhotel {
	
	public static void main(String[] args) {
		
	Huesped h1= new Huesped ("CLI-09ES","Juan Martinez Ruiz","juanmr09@gmail.com","GOLD");
	ReservaHotel r1= new ReservaHotel("RES-2027",h1,LocalDate.of(2027, 6, 10),7);

	try {
		h1.setCodigoCliente("PAS-02PT");
	}catch(IllegalArgumentException ex) {
		System.out.println("Error: "+ ex.getMessage());
	}
	try {
		r1.setLocalizador("RES-ABCD");
	}catch(IllegalArgumentException ex) {
		System.out.println("Error: "+ ex.getMessage());
	}
	try {
		r1.setFechaEntrada(LocalDate.of(2025, 6, 10));;
	}catch(IllegalArgumentException ex) {
		System.out.println("Error: "+ ex.getMessage());
	}
	
	}
}
