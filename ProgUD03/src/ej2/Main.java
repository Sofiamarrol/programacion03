package ej2;

public class Main {
	
public static void main(String[] args) {
		
		Usuario us= new Usuario("Pablo","pablooj@gmail.com","pablool98","CLIENTE",true);
		us.cambiarPassword ("12345h33","123456bB");
		System.out.println(us);
		
		try {
			us.setEmail("hola");
			us.setPassword("989jjj");
			us.setUsername("      Adri");
		} catch (IllegalArgumentException e) {
			System.out.println("Error:" +e.getMessage());
		}
	}
}


