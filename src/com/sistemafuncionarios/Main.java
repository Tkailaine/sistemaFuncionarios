package com.sistemafuncionarios;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

	public static void main(String[] args) {

		List<Funcionario> funcionarios = new ArrayList<>();

		// Inserindo funcionários
		funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
		funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
		funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
		funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
		funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
		funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
		funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
		funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
		funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
		funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));

		// Remover João
		funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));

		// Formatar data
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

		// Imprimir funcionários
		System.out.println("\nFuncionários:");
		for (Funcionario f : funcionarios) {
			System.out.println(
				f.getNome() + " - " +
				f.getDataNascimento().format(formatter) + " - " +
				f.getSalario() + " - " +
				f.getFuncao()
			);
		}

		// Aumento de 10%
		for (Funcionario f : funcionarios) {
			f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")));
		}

		// Agrupar por função map
		Map<String, List<Funcionario>> mapa = new HashMap<>();

		for (Funcionario f : funcionarios) {
			if (!mapa.containsKey(f.getFuncao())) {
				mapa.put(f.getFuncao(), new ArrayList<>());
			}
			mapa.get(f.getFuncao()).add(f);
		}

		// Mostrar agrupados
		System.out.println("\nFuncionários (por função):");
		for (String funcao : mapa.keySet()) {
			System.out.println(funcao);
			for (Funcionario f : mapa.get(funcao)) {
				System.out.println(" - " + f.getNome());
			}
		}

		// Aniversariantes mês 10 e 12
		System.out.println("\nAniversariantes mês 10 e 12:");
		for (Funcionario f : funcionarios) {
			int mes = f.getDataNascimento().getMonthValue();
			if (mes == 10 || mes == 12) {
				System.out.println(f.getNome());
			}
		}

		// Funcionário mais velho
		Funcionario maisVelho = funcionarios.get(0);

		for (Funcionario f : funcionarios) {
			if (f.getDataNascimento().isBefore(maisVelho.getDataNascimento())) {
				maisVelho = f;
			}
		}

		int idade = Period.between(maisVelho.getDataNascimento(), LocalDate.now()).getYears();

		System.out.println("\nMais velho: " + maisVelho.getNome() + " - " + idade + " anos");

		// Ordem alfabética
		funcionarios.sort((a, b) -> a.getNome().compareTo(b.getNome()));

		System.out.println("\nOrdem alfabética:");
		for (Funcionario f : funcionarios) {
			System.out.println(f.getNome());
		}

		// Total salários
		BigDecimal total = BigDecimal.ZERO;
		for (Funcionario f : funcionarios) {
			total = total.add(f.getSalario());
		}
		
		total = total.setScale(2, RoundingMode.HALF_UP);

		System.out.println("\nTotal salários: R$" + total);

		// Salários mínimos
		BigDecimal minimo = new BigDecimal("1212.00");

		System.out.println("\nSalários mínimos:");
		for (Funcionario f : funcionarios) {
			BigDecimal qtd = f.getSalario().divide(minimo, 2, java.math.RoundingMode.HALF_UP);
			System.out.println(f.getNome() + ": " + qtd);
		}
	}
}