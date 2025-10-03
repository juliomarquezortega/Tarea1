package Prueba;

import java.util.Scanner;

public class ejercicio1 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		String nombre;
		System.out.println("Dime tu nombre");
		nombre = scanner.nextLine();
		System.out.println("Su nombre es " + nombre);
		
		String apellidos;
		System.out.println("Dime tus apellidos");
		apellidos = scanner.nextLine();
		System.out.println("Tus apelldios son " + apellidos);
		
		int num;
		System.out.println("Dime tu edad ");
		num = scanner.nextInt();
		System.out.println("Tu edad  es " + num);
		
		String direccion;
		System.out.println("Dime tu direccion ");
		direccion = scanner.nextLine();
		System.out.println("Tu edad  es " + direccion);
		
		double Alt;
		System.out.println("Dime tu altura ");
		Alt = scanner.nextDouble();
		System.out.println("Tu altura  es " + Alt);
		
		double Peso;
		System.out.println("Dime tu peso ");
		Peso = scanner.nextDouble();
		System.out.println("Tu peso  es " + Peso);
	}

}
