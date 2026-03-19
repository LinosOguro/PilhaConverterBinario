package controller;

import br.elinos.pilhaInt.*;

public class ConverterBinario {
	
	public String deBin(int decimal) throws Exception {
		
		if (decimal == 0) {
			return "0";
		}
		
		PilhaInt pilha = new PilhaInt();
		
		while (decimal > 0) {
			int resto = decimal % 2;
			pilha.Push(resto);
			decimal = decimal / 2;
		}
		
		String binario = "";
		
		while (!pilha.isEmpty()) {
			binario += pilha.Pop();
		}
		
		return binario;
	}
}
