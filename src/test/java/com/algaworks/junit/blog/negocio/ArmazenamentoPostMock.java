package com.algaworks.junit.blog.negocio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import com.algaworks.junit.blog.armazenamento.ArmazenamentoPost;
import com.algaworks.junit.blog.modelo.Editor;
import com.algaworks.junit.blog.modelo.Post;




public class ArmazenamentoPostMock implements ArmazenamentoPost {

	public boolean chamouSalvar = false;



	@Override
	public Post salvar(Post post) {
		chamouSalvar = true;

		if (post.getId() == null) {
			post.setId(1L);
		}

		return post;
	}



	@Override
	public Optional<Post> encontrarPorId(Long post) {
		if (post == 1L) {
			Post p = new Post("Sobre java", "Conteúdo do post sobre Java",
					new Editor("Ronaldo", "ro@ro.ro", BigDecimal.TEN, true), false, false);
			p.setId(1L);
			return Optional.of(p);
		}

		return Optional.empty();
	}



	@Override
	public void remover(Long postId) {
		// TODO: Auto-generated method stub

	}



	@Override
	public List<Post> encontrarTodos() {
		// TODO: Auto-generated method stub
		return null;
	}

}
