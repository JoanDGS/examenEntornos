package ordenarNumeros;

import java.util.Scanner;

public class examenParte2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		// Mostrar menú
		System.out.println("===== MENÚ DE OPCIONES =====");
		System.out.println("1. Área de un triángulo");
		System.out.println("2. Área de un círculo");
		System.out.println("3. Área de un cono");
		System.out.println("4. Área de un cilindro");
		System.out.println("5. Volumen de una esfera");
		System.out.println("6. Salir");
		System.out.print("Elige una opción (1-6): ");

		int opcion = sc.nextInt();

		if (opcion == 1) {
			// Opción 1: área de un triángulo
			System.out.print("Introduce la base: ");
			double base = sc.nextDouble();

			System.out.print("Introduce la altura: ");
			double altura = sc.nextDouble();

			double area = (base * altura) / 2;

			System.out.println("El área del triángulo es: " + area);
		}

		if (opcion == 2) {
			// Opción 2: área de un círculo
			System.out.print("Introduce el radio: ");
			double radio = sc.nextDouble();

			double area = Math.PI * radio * radio;

			System.out.println("El área del círculo es: " + area);
		}

		if (opcion == 3) {
			// Opción 3: área de un cono
			System.out.print("Introduce el radio del cono: ");
			double radio = sc.nextDouble();

			System.out.print("Introduce la generatriz del cono: ");
			double generatriz = sc.nextDouble();

			double area = Math.PI * radio * (radio + generatriz);

			System.out.println("El área del cono es: " + area);
		}

		if (opcion == 4) {
			System.out.print("Introduce el radio del cilindro: ");
			double radio = sc.nextDouble();

			System.out.print("Introduce la altura del cilindro: ");
			double altura = sc.nextDouble();

			double area = 2 * Math.PI * radio * (radio + altura);

			System.out.println("El área del cilindro es: " + area);
		}
		
		if (opcion == 5) {
            System.out.print("Introduce el radio de la esfera: ");
            double radio = sc.nextDouble();

            double volumen = (4.0 / 3.0) * Math.PI * Math.pow(radio, 3);

            System.out.println("El volumen de la esfera es: " + volumen);
        }
		
		if (opcion == 6) {
            System.out.println("Saliendo del programa...");
        }
		
		sc.close();

	}

}
