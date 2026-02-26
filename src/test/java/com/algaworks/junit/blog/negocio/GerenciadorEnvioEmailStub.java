package com.algaworks.junit.blog.negocio;

public class GerenciadorEnvioEmailStub extends GerenciadorEnvioEmail {

	@Override
	public void enviarEmail(Mensagem mensagem) {
		System.out.println("Envio de email simulado para: " + mensagem.getDestinatario());
	}

}
