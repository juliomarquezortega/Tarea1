package Prueba;

public class Ejercicio4 { 
	public enum Cantidad {PEQUEÑA, MEDIANA, GRANDE, EXTRAGRANDE};
	public static void main(String[] args) {
		Cantidad pequeña = Cantidad.PEQUEÑA;
		Cantidad mediana = Cantidad.MEDIANA;
		Cantidad grande = Cantidad.GRANDE;
		Cantidad extragrande = Cantidad.EXTRAGRANDE;
		
		System.out.println("Esta es la mas pequeña " + pequeña);
		System.out.println("Esta es la cantidad pequeña " + mediana );
		System.out.println("Esta es la cantidad grande " + grande);
		System.out.println("Esta es la cantidad mas grande " + extragrande);
		
	}

}
