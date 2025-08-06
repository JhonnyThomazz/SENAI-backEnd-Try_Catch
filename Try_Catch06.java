package aula01_hierarquiaDeErros;

import java.util.Scanner;

public class Try_Catch06 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int numeroUser;
		try {
		System.out.print("Escolha um número de 1 a 3: ");
		numeroUser = scanner.nextInt();
		}
		catch(Exception error) {
			System.out.println("\n[!!Dados inválidos ou erro de digitação!!]");
			System.out.println("[!!Por favor, escolha um número entre UM(1) e TRÊS(3)!!]");
			scanner.close();
			return;
		}
		switch (numeroUser) {
		case 1:
			System.out.println("O número escolhido foi 1");
			break;
		case 2:
			System.out.println("O número escolhido foi 2");
			break;
		case 3:
			System.out.println("O número escolhido foi 3");
			break;
		default :
			System.out.println("O número escolhido é inválido! Digite um número de 1 a 3.");
		} 
		scanner.close();
	}

}
