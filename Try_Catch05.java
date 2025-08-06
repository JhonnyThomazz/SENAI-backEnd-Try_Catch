package aula01_hierarquiaDeErros;

import java.util.Scanner;

public class Try_Catch05 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		double v1 = 0, v2 = 0, v3 = 0;
		try {
			System.out.print("Informe o valor 1: ");
			v1 = scanner.nextDouble();

			System.out.print("Infome o valor 2: ");
			v2 = scanner.nextDouble();

			System.out.print("Informe o valor 3: ");
			v3 = scanner.nextDouble();
		} 
		catch (Exception error) {
			System.out.println("\n[!!Dados inseridos inválidos ou erro de digitação!!]");
			scanner.close();
			return;
		}

		if (v1 == v2 && v1 == v3) {
			System.out.println("\nTodos os valores são iguais");
		} 
		else if (v1 > v2 && v1 > v3) {
			System.out.println("\nO primeiro valor é o maior. " + "(" + v1 + ")");
		} 
		else if (v2 > v3) {
			System.out.println("\nO segundo valor é o maior. " + "(" + v2 + ")");
		} 
		else {
			System.out.println("\nO terceiro valor é o maior. " + "(" + v3 + ")");
		}
		scanner.close();
	}

}
