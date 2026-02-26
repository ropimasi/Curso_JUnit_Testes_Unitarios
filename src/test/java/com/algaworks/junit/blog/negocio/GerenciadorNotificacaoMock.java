package com.algaworks.junit.blog.negocio;

import com.algaworks.junit.blog.modelo.Notificacao;

public class GerenciadorNotificacaoMock implements GerenciadorNotificacao {

	@Override
	public void enviar(Notificacao notificacao) {
		System.out.println("MOCKING: Envio de notificação: " + notificacao.getConteudo());
		
	}

}
