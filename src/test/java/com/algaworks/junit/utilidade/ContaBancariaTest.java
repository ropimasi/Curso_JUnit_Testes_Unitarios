package com.algaworks.junit.utilidade;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;




class ContaBancariaTest {

	@Nested
	class Constructor {
		@Test
		public void deveCriarContaBancariaComSaldoInicial() {
			//cenário
			ContaBancaria conta = new ContaBancaria(new java.math.BigDecimal("100.00"));

			//verificação
			assertEquals(new java.math.BigDecimal("100.00"), conta.saldo());
		}



		@Test
		public void deveLancarExceptionAoCriarContaComSaldoNulo() {
			assertThrows(IllegalArgumentException.class, () -> {
				new ContaBancaria(null);
			});
		}
	}



	@Nested
	class Saldo {
		@Test
		public void deveRetornarSaldoCorreto() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(500));

			// Verificação.
			assertEquals(BigDecimal.valueOf(500), conta.saldo());
		}
	}



	@Nested
	class Saque {
		@Test
		public void deveRealizarSaqueComSaldoSuficiente() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Ação.
			conta.saque(BigDecimal.valueOf(50));

			// Verificação.
			assertEquals(BigDecimal.valueOf(150), conta.saldo());
		}



		@Test
		public void deveLancarExceptionAoRealizarSaqueComSaldoInsuficiente() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Verificação.
			assertThrows(RuntimeException.class, () -> {
				conta.saque(BigDecimal.valueOf(200.01));
			});
		}



		@Test
		public void deveLancarExceptionAoRealizarSaqueComValorNulo() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Verificação.
			assertThrows(IllegalArgumentException.class, () -> {
				conta.saque(null);
			});
		}



		@Test
		public void deveLancarExceptionAoRealizarSaqueComValorZero() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Verificação.
			assertThrows(IllegalArgumentException.class, () -> {
				conta.saque(BigDecimal.valueOf(0));
			});
		}
	}



	@Nested
	class deposito {
		@Test
		public void deveRealizarDepositoComValorValido() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Ação.
			conta.deposito(BigDecimal.valueOf(100));

			// Verificação.
			assertEquals(BigDecimal.valueOf(300), conta.saldo());
		}



		@Test
		public void deveLancarExceptionAoRealizarDepositoComValorNulo() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Verificação.
			assertThrows(IllegalArgumentException.class, () -> {
				conta.deposito(null);
			});
		}



		@Test
		public void deveLancarExceptionAoRealizarDepositoComValorNegativo() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Verificação.
			assertThrows(IllegalArgumentException.class, () -> {
				conta.deposito(BigDecimal.valueOf(-1));
			});
		}



		@Test
		public void deveLancarExceptionAoRealizarDepositoComValorZero() {
			// Cenário.
			ContaBancaria conta = new ContaBancaria(BigDecimal.valueOf(200));

			// Verificação.
			assertThrows(IllegalArgumentException.class, () -> {
				conta.deposito(BigDecimal.valueOf(0));
			});
		}
	}

}
