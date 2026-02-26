package com.algaworks.junit.blog.utilidade;

import java.math.BigDecimal;
import com.algaworks.junit.blog.modelo.Editor;



//Classe estática utilitária.
public class EditorTestMother {

	// Construtor privado para evitar instanciação.
	private EditorTestMother() {
	}



	public static Editor.Builder umEditorNovo() {
		return Editor.builder().comId(null).comNome("Habibi").comEmail("ha@ha.ha")
				.comValorPagoPorPalavra(BigDecimal.TEN).comPremium(true);
	}



	public static Editor.Builder umEditorExistente() {
		return umEditorNovo().comId(1L);
	}

	/*
	public static Editor.Builder umEditorNovoNomeHabibi() {
		return umEditorNovo().comId(1L);
				//new Editor(null, "Habibi", "ha@ha.ha", BigDecimal.TEN, true);
	}
	
	
	
	public static Editor umEditorNovoNomeRonaldo() {
		return new Editor(null, "Ronaldo", "ro@ro.ro", BigDecimal.TEN, true);
	}
	
	
	
	public static Editor umEditorComIdExistenteNomeRonaldo() {
		return new Editor(1L, "Ronaldo", "ro@ro.ro", BigDecimal.TEN, true);
	}
	
	
	
	public static Editor umEditorComIdExistenteNomeHabibi() {
		return new Editor(1L, "Habibi", "ha@ha.ha", BigDecimal.TEN, true);
	}
	
	
	
	public static Editor umEditorComIdExistente(Long id, String nome) {
		String iniciais = nome.length() >= 2 ? nome.substring(0, 2).toLowerCase() : nome.toLowerCase();
		String email = iniciais + "@" + iniciais + "." + iniciais;
	
		return new Editor(id, nome, email, BigDecimal.TEN, true);
	}
	
	*/



	public static Editor.Builder umEditorComIdInexistente() {
		return umEditorNovo().comId(99L);
	}

}

//
//
//
//
//
//
//
//
//
