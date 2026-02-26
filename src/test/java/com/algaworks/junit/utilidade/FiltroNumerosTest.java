package com.algaworks.junit.utilidade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;



@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class FiltroNumerosTest {

	// Given, When, Then.
	
	@Test
	public void Dado_lista_numeros_Quando_filtrar_pares_Entao_retornar_apenas_numeros_pares() {
		// Arrange.
		List<Integer> numeros = Arrays.asList(1, 2, 3, 4);
		List<Integer> numerosParesEsperados = Arrays.asList(2, 4);
		List<Integer> resultadoFiltro;
		
		// Action.
		resultadoFiltro = FiltroNumeros.numerosPares(numeros);

		// Assert.
		assertEquals(numerosParesEsperados, resultadoFiltro);
		assertIterableEquals(numerosParesEsperados, resultadoFiltro);
	}
	
	@Test
	public void Dado_lista_numeros_Quando_filtrar_impares_Entao_retornar_apenas_numeros_impares() {
		// Arrange.
		List<Integer> numeros = Arrays.asList(1, 2, 3, 4);
		List<Integer> numerosImparesEsperados = Arrays.asList(1, 3);
		List<Integer> resultadoFiltro;
		
		// Action.
		resultadoFiltro = FiltroNumeros.numerosImpares(numeros);

		// Assert.
		assertEquals(numerosImparesEsperados, resultadoFiltro);
		assertIterableEquals(numerosImparesEsperados, resultadoFiltro);
	}

}
