package aula01_hierarquiaDeErros;

import java.util.Scanner;

public class Try_Catch {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		int a, b, c;
		
		a= 10;
		System.out.println("Digite um número: ");
		b = scanner.nextInt();
		try {
			c = a/ b;
			System.out.println("Valor de C: " + c);
		}catch (ArithmeticException erro) {
			System.out.println("Não existe divisão por zero!");
		} scanner.close();

	}

}
