package Nprimo;

import java.util.Scanner;

public class VerificarPrimo {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Informe um nª: ");
		int n = s.nextInt();
		boolean Nprimo = true;
		if (n < 1) {
//			Número impar é maior que 1
			Nprimo = false;
		} else {
//			o laço se inicia em 2 pq todo número já é
//			divisível por si prórpio então 1 não é critério, 
//			e se repete enquanto i for menor ou igual a raiz quadrada de n
			for (int i = 2; i < Math.sqrt(n); i++) {
				if (n % i == 0) {
					Nprimo= false;
				}
			}
		}

		if(Nprimo) {
			System.out.println(n+" é um número primo");
		}else {
			System.out.println(n+" não é primo");
		}

	}

}
