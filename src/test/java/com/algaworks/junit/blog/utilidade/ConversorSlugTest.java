package com.algaworks.junit.blog.utilidade;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

public class ConversorSlugTest {

	@Test
	void deveConverterJuntoComCodigo() {
		
		/* Para instanciar o geradorCodigoMock static é obrigatório instanciá-lo dentro do try-with-resource. */
		try (MockedStatic<GeradorCodigo> geradorCodigoMockStatic = Mockito.mockStatic(GeradorCodigo.class)) {
			geradorCodigoMockStatic.when(GeradorCodigo::gerar).thenReturn("123456");
			
			String slug = ConversorSlug.converterJuntoComCodigo("olá mundo java");
			
			Assertions.assertEquals("ola-mundo-java-123456", slug);
		}
		
	}
	
	
}
