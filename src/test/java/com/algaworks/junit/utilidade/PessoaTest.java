package com.algaworks.junit.utilidade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PessoaTest {

    @Test
    public void assercaoAgrupada() {
        Pessoa pessoa = new Pessoa("Ronaldo", "Silva");
		
        assertAll("Asserções de Pessoa",
        		() -> assertEquals("Ronaldo", pessoa.getNome()),
				() -> assertEquals("Silva", pessoa.getSobrenome()),
				() -> assertEquals("Ronaldo Silva", pessoa.getNomeCompleto()));
        
    }

}