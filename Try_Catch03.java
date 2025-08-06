package aula01_hierarquiaDeErros;

import java.util.ArrayList;

public class Try_Catch03 {

	public static void main(String[] args) {
		ArrayList<String> nomes = new ArrayList<>();

		nomes.add("Alice");
		nomes.add("Bob");
		nomes.add("Charlie");

		try {
			System.out.println("Nome: " + nomes.get(5));
		} catch (Exception error) {
			System.out.println("\n[Nome não encontrado!]");
		}

	}

}
