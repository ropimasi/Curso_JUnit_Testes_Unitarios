package com.algaworks.junit.blog.negocio;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import com.algaworks.junit.blog.modelo.Editor;
import com.algaworks.junit.blog.modelo.Ganhos;
import com.algaworks.junit.blog.modelo.Post;
import com.algaworks.junit.blog.utilidade.ProcessadorTextoSimples;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;




@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class CalculadoraGanhosTest {

	static CalculadoraGanhos calculadora;
	Editor autor;
	Post post;



	@BeforeAll
	static void beforeAll() {
		System.out.println("Antes de todos os testes.");

		calculadora = new CalculadoraGanhos(new ProcessadorTextoSimples(), BigDecimal.TEN);
	}



	@BeforeEach
	void beforeEach() {
		System.out.println("Antes de cada os testes.");

		autor = new Editor(1L, "Ronaldo", "ronaldo@email", new BigDecimal(5), true);

		post = new Post(1L, "Ecossistema Java", "O ecossistema do Java é muito maduro!", autor,
				"ecossistema-java-abc123", null, false, false);
	}

	/*
	@AfterEach
	void afterEach() {
		System.out.println("Depois de cada os testes.");
	}
	
	
	
	@AfterAll
	static void afterAll() {
		System.out.println("Depois de todos os testes.");
	}
	*/



	@Test
	public void Dado_post_e_autor_premium_Quando_calcular_ganhos_Entao_retornar_valor_com_bonus() {
		Ganhos ganhos = calculadora.calcular(post);
		assertEquals(new BigDecimal(45), ganhos.getTotalGanho());
	}



	@Test
	public void Dado_post_e_autor_nao_premium_Quando_calcular_ganhos_Entao_retornar_valor_sem_bonus() {
		autor.setPremium(false);
		Ganhos ganhos = calculadora.calcular(post);
		assertEquals(new BigDecimal(35), ganhos.getTotalGanho());
	}



	@Test
	public void Dado_post_e_autor_Quando_calcular_ganhos_Entao_retornar_quantidade_de_palavras_no_post() {
		Ganhos ganhos = calculadora.calcular(post);
		assertEquals(7, ganhos.getQuantidadePalavras());
	}



	@Test
	public void Dado_post_e_autor_Quando_calcular_ganhos_Entao_retornar_valor_pago_por_palavra_do_autor() {
		Ganhos ganhos = calculadora.calcular(post);
		assertEquals(autor.getValorPagoPorPalavra(), ganhos.getValorPagoPorPalavra());
	}

}
