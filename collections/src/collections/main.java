package collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("=== 1ª PARTE: Ordenação de Nomes ===");
		System.out.print("Digite os nomes separados por vírgula: ");
		String entrada = scanner.nextLine();

		String[] nomes = entrada.split(",");

		for (int i = 0; i < nomes.length; i++) {
			nomes[i] = nomes[i].trim();
		}

		Arrays.sort(nomes);

		System.out.println("\nNomes em ordem alfabética:");
		for (String nome : nomes) {
			System.out.println("- " + nome);
		}

		System.out.println("\n=== 2ª PARTE: Separação por Gênero ===");
		System.out.print("Quantas pessoas deseja cadastrar? ");
		int quantidade = Integer.parseInt(scanner.nextLine());

		List<String> masculino = new ArrayList<>();
		List<String> feminino = new ArrayList<>();

		for (int i = 1; i <= quantidade; i++) {
			System.out.println("\n--- Pessoa " + i + " ---");

			System.out.print("Nome: ");
			String nome = scanner.nextLine();

			System.out.print("Gênero (M/F): ");
			String genero = scanner.nextLine().trim().toUpperCase();

			if (genero.equals("M")) {
				masculino.add(nome);
			} else if (genero.equals("F")) {
				feminino.add(nome);
			} else {
				System.out.println("Gênero inválido! Pessoa não foi adicionada.");
			}
		}

		System.out.println("\n=== Resultado ===");
		System.out.println("Lista Masculino: " + masculino);
		System.out.println("Lista Feminino:  " + feminino);

		scanner.close();
	}

}