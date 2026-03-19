package view;

import java.util.Scanner;

import controller.ConverterBinario;

public class Principal {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		ConverterBinario cb = new ConverterBinario();
		
		System.out.println("Digite um número inteiro (0 a 1000): ");
		int n = ler.nextInt();
		
		if (n < 0 || n > 1000) {
			System.err.println("Número inválido.");
		} else {
			try {
				String bin = cb.deBin(n);
				System.out.println("Binário: " + bin);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		ler.close();
	}
}
