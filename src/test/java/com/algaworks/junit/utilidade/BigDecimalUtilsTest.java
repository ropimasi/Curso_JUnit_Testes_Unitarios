package com.algaworks.junit.utilidade;

import java.math.BigDecimal;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;



public class BigDecimalUtilsTest {

	@ParameterizedTest
	@CsvSource({
		"1.00, 1.0",
		"2.50, 2.500",
		"9.0, 9" })
	void iguais(BigDecimal x, BigDecimal y) {
		Assertions.assertTrue(BigDecimalUtils.iguais(x, y));
	}


	@ParameterizedTest
	@CsvSource({
		"1.00, 1.01",
		"2.50, 2.501",
		"9.0, 0.9" })
	void diferentes(BigDecimal x, BigDecimal y) {
		Assertions.assertFalse(BigDecimalUtils.iguais(x, y));
	}


	@ParameterizedTest
	@CsvFileSource(resources = "/numeros.csv")
	void diferentesArquivoCsv(BigDecimal x, BigDecimal y) {
		Assertions.assertFalse(BigDecimalUtils.iguais(x, y));
	}

}
