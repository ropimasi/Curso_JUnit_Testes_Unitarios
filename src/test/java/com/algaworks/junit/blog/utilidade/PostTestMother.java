package com.algaworks.junit.blog.utilidade;

import com.algaworks.junit.blog.modelo.Post;




// Classe estática utilitária.
public class PostTestMother {

	// Construtor privado para evitar instanciação.
	private PostTestMother() {
	}



	public static Post.Builder umPostNovo() {
		return Post.builder().comId(null).comTitulo("Sobre Java").comConteudo("Conteúdo do post sobre Java")
				.comAutor(EditorTestMother.umEditorNovo().build()).comPago(true).comPublicado(true);
	}
	
	public static Post.Builder umPostExistente(){
		return umPostNovo().comId(1L);
	}
	
	public static Post.Builder umPostComIdInexistente() {
		return umPostNovo().comId(99L);
	}
}
