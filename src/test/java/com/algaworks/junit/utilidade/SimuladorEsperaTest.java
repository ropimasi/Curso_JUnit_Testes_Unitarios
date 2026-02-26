package com.algaworks.junit.utilidade;

import java.time.Duration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;




class SimuladorEsperaTest {

	@Test
	//@Disabled("Não é mais necessário.")
	//@EnabledIfEnvironmentVariable(named = "ENV", matches = "DEV")
	void deveEsperarENaoDarTimeout() {
		//Assertions.assertTimeout(Duration.ofSeconds(2),
		//		() -> SimuladorEspera.esperar(Duration.ofSeconds(3)));
	
		String env = System.getenv("ENV");
		System.out.println("Ambiente: " + env);
		
		Assumptions.assumeTrue("DEV".equals(System.getenv("ENV"))
				, "Abortando teste: Só deve ser executado em DEV.");
		
		Assertions.assertTimeoutPreemptively(Duration.ofSeconds(3),
				() -> SimuladorEspera.esperar(Duration.ofSeconds(5)));
	}
}