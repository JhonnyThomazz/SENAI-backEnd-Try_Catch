package aula01_hierarquiaDeErros;

import java.util.Scanner;

public class Try_Catch04 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double x;
		try {
		System.out.print("Informe uma nota: ");
		x = scanner.nextDouble();
		}
		catch (Exception error) {
			System.out.println("\n[Dados inseridos inválidos ou erro de digitação!");
			scanner.close();
			return;
		}
		
		if (x >= 6) {
			System.out.println(" Você está aprovado!");
		} 
		else if (x < 6 && x >= 4) {
			System.out.println("Em avaliação!");
		} 
		else {
			System.out.println("Você está reprovado!");
		}
		scanner.close();
	}

}
