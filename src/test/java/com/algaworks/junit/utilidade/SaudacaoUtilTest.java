package com.algaworks.junit.utilidade;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;



@DisplayName("Teste de Saudações")
@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class SaudacaoUtilTest {

	@Test
	@DisplayName("Bom dia às 5h")
	public void saudarBomDiaApartir5h() {
		// Arrange.
		String saudacao;
		String saudacaoEsperada = "Bom dia";
		int horaValida = 5;

		// Action.
		saudacao = SaudacaoUtil.saudar(horaValida).toUpperCase(); // toUpperCase() para simular um erro proposital.
		
		// Assert.
		//assertEquals("Bom dia", saudacao, "Saudação incorreta para o horário da manhã"); // JUnit.
		
		Assertions.assertThat(saudacao)
				.as("Validando se a saudação é '%s'", saudacaoEsperada)
				.withFailMessage("Erro: Saudação incorreta para o horário da manhã. Resultado: '%s'", saudacao)
				.isEqualTo(saudacaoEsperada); // AssertJ.
	}


	@Test
	@DisplayName("Boa noite às 4h")
	public void saudarBoaNoite4h() {
		// Arrange.
		String saudacao;
		String saudacaoEsperada = "Boa noite";
		int horaValida = 4;

		// Action.
		saudacao = SaudacaoUtil.saudar(horaValida).toUpperCase(); // toUpperCase() para simular um erro proposital.

		// Assert.
		//assertEquals("Boa noite", saudacao, "Saudação incorreta para o horário da noite"); // JUnit.
		
		// AssertJ.
		Condition<String> boaNoite = new Condition<String>(
				(string) -> string.equals(saudacaoEsperada),
				"Saudação para o horário da noite: '%s'", saudacaoEsperada);
		
		Assertions.assertThat(saudacao).is(boaNoite);
				//.as("Validando se a saudação é '%s'", saudacaoEsperada)
				//.withFailMessage("Erro: Saudação incorreta para o horário da noite. Resultado: '%s'", saudacao)
				//.isEqualTo(saudacaoEsperada);
	}


	@Test
	public void Dado_horario_matutino_valido_Quando_saudar_Entao_saudar_bom_dia() {
		// Arrange.
		String saudacao;
		int horaValida = 9;

		// Action.
		saudacao = SaudacaoUtil.saudar(horaValida);

		// Assert.
		//Assertions.assertTrue(saudacao.equals("Bom dia"));
		assertEquals("Bom dia", saudacao, "Saudação incorreta para o horário da manhã");
	}


	@Test
	public void Dado_horario_vespertino_valido_Quando_saudar_Entao_saudar_boa_tarde() {
		// Arrange.
		String saudacao = SaudacaoUtil.saudar(15);
		int horaValida = 15;

		// Action.
		saudacao = SaudacaoUtil.saudar(horaValida);

		// Assert.
		assertEquals("Boa tarde", saudacao, "Saudação incorreta para o horário da tarde");
	}


	@Test
	public void Dado_horario_noturno_valido_Quando_saudar_Entao_saudar_boa_noite() {
		// Arrange.
		String saudacao;
		int horaValida = 22;

		// Action.
		saudacao = SaudacaoUtil.saudar(horaValida);

		// Assert.
		assertEquals("Boa noite", saudacao, "Saudação incorreta para o horário da noite");
	}


	@Test
	public void Dado_horario_invalido_Quando_saudar_Entao_lancar_exception() {
		// Arrange.
		int horaInvalida = 25;

		// Action.
		//Executable chamadaInvalidaDoMetodo = () -> SaudacaoUtil.saudar(horaInvalida);

		// Assert.
		// JUnit.
		//IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, chamadaInvalidaDoMetodo);
		//assertEquals("Hora inválida", excecao.getMessage());
		
		// AssertJ.
		IllegalArgumentException ex = Assertions.catchThrowableOfType(
				() -> SaudacaoUtil.saudar(horaInvalida), IllegalArgumentException.class);
		Assertions.assertThat(ex).hasMessage("Hora inválida");
		
		// Ou...com outra legibilidade...
		
		Assertions.assertThatThrownBy(() -> SaudacaoUtil.saudar(horaInvalida))
				.isInstanceOf(IllegalArgumentException.class)
				.hasMessage("Hora inválida");
	}


	@Test
	public void Dado_horario_valido_Quando_saudar_Entao_nao_lancar_exception() {
		// Arrange.
		int horaInvalida = 10;

		// Action.
		Executable chamadaInvalidaDoMetodo = () -> SaudacaoUtil.saudar(horaInvalida);

		// Assert.
		assertDoesNotThrow(() -> chamadaInvalidaDoMetodo);
	}


	@ParameterizedTest
	@ValueSource(ints = { 5, 6, 7, 8, 9, 10, 11 })
	public void Dado_horario_matinal_valido_Quando_saudar_Entao_saudar_bom_dia(int horaValida) {
		// Arrange.
		String saudacao;

		// Action.
		saudacao = SaudacaoUtil.saudar(horaValida);

		// Assert.
		assertEquals("Bom dia", saudacao, "Saudação incorreta para o horário da manhã");
	}

}