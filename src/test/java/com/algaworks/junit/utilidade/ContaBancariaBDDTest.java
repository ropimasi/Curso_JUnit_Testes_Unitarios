package com.algaworks.junit.utilidade;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;




@DisplayName("Testes para conta bancária")
class ContaBancariaBDDTest {

	@Nested
	@DisplayName("Dado conta bancária com saldo $ 10,00")
	class ContaBancariaComSaldo {

		private ContaBancaria conta;



		@BeforeEach
		void beforeEach() {
			conta = new ContaBancaria(BigDecimal.TEN);
		}



		@Nested
		@DisplayName("Quando sacar valor suficiente")
		class SaqueValorSuficiente {

			private BigDecimal valorSaqueSuficiente = new BigDecimal(9);



			@Test
			@DisplayName("Então sacar sem lançar exceção")
			void sacarSemLancarExcecao() {
				assertDoesNotThrow(() -> conta.saque(valorSaqueSuficiente));
			}



			@Test
			@DisplayName("Então saldo é atualizado corretamente")
			void saldoAtualizadoCorretamente() {
				conta.saque(valorSaqueSuficiente);
				assertEquals(new BigDecimal(1), conta.saldo());
			}

		}



		@Nested
		@DisplayName("Quando sacar valor insuficiente")
		class SaqueValorInsuficiente {

			private BigDecimal valorSaqueInsuficiente = new BigDecimal(11);



			@Test
			@DisplayName("Então lançar exceção por saldo insuficiente")
			void lancarExcecaoSaldoInsuficiente() {
				assertThrows(RuntimeException.class, () -> conta.saque(valorSaqueInsuficiente));
			}



			@Test
			@DisplayName("Então saldo permanece inalterado")
			void saldoPermaneceInalterado() {
				try {
					conta.saque(valorSaqueInsuficiente);
				} catch (RuntimeException e) {
					// Exceção esperada, ignorá-la.
				}
				assertEquals(BigDecimal.TEN, conta.saldo());
			}
		}
	}



	@Nested
	@DisplayName("Dado conta bancária com saldo $ 0,00")
	class ContaBancariaComSaldoZero {

		private ContaBancaria conta;



		@BeforeEach
		void beforeEach() {
			conta = new ContaBancaria(BigDecimal.ZERO);
		}



		@Nested
		@DisplayName("Quando sacar valor maior que zero")
		class SaqueValorMaiorQueZero {

			private BigDecimal valorSaqueMaiorQueZero = new BigDecimal(0.1);



			@Test
			@DisplayName("Então não sacar e lançar exceção")
			void naoSacarLancarExcecao() {
				assertThrows(RuntimeException.class, () -> conta.saque(valorSaqueMaiorQueZero));
			}



			@Test
			@DisplayName("Então saldo permanece zero")
			void saldoPermaneceZero() {
				try {
					conta.saque(valorSaqueMaiorQueZero);
				} catch (RuntimeException e) {
					// Exceção esperada, ignorá-la.
				}
				assertEquals(BigDecimal.ZERO, conta.saldo());
			}
		}



		@Nested
		@DisplayName("Quando efetuar depósito de $8,00")
		class DepositoOitoReais {

			private BigDecimal valorDeposito = new BigDecimal(8);



			@Test
			@DisplayName("Então saldo é atualizado corretamente")
			void saldoAtualizadoCorretamente() {
				conta.deposito(valorDeposito);
				assertEquals(new BigDecimal(8), conta.saldo());
			}

		}

	}

}
