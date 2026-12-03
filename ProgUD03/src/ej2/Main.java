package ej2;

public class Main {
	
public static void main(String[] args) {
		
		Usuario us= new Usuario("Pablo","pablooj@gmail.com","pablool98",RolUsuario.CLIENTE,true);
		
		System.out.println(us);
		
		try {
			Usuario s = new Usuario("Martí","martinlpez","mar98",RolUsuario.ADMIN,false);
		} catch (IllegalArgumentException e) {
			System.out.println("Error:" +e.getMessage());
		}
	}
}


