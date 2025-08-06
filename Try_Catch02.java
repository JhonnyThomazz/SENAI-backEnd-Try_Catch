package aula01_hierarquiaDeErros;

import java.util.Scanner;

public class Try_Catch02 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int a, b;
		try {
			System.out.print("Informe o primeiro valor: ");
			a = scanner.nextInt();

			System.out.print("Informe o segundo valor: ");
			b = scanner.nextInt();
		} catch (Exception erro) {
			System.out.println("\n[Erro! O número digitado não é inteiro ou houve um erro de digitação!]");
			System.out.println("[Por favor, informe um valor do tipo inteiro.]");

			scanner.close();
			return;
		}
		System.out.println("------------------------------");
		System.out.println("Resultados: ");
		System.out.println("\nSoma: " + (a + b));
		System.out.println("Subtração: " + (a - b));
		System.out.println("Multiplicação: " + (a * b));

		try {
			System.out.println("Divisão inteira: " + (a % b));
			System.out.println("Divisão exata: " + ((double) a / b));
		} catch (ArithmeticException erro) {
			System.out.println("\n[Não existe divisão por zero!]");

		}
		scanner.close();
	}
}
