package com.algaworks.junit.blog.negocio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Test;
import com.algaworks.junit.blog.exception.RegraNegocioException;
import com.algaworks.junit.blog.modelo.Editor;




@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class CadastroEditorComStubTest {

	CadastroEditor cadastroEditor;
	ArmazenamentoEditorStub armazenamentoEditorStub;
	Editor editor;



	@BeforeEach
	void beforeEach() {
		editor = new Editor(null, "Ronaldo", "ro@ro.ro", BigDecimal.TEN, true);
		armazenamentoEditorStub = new ArmazenamentoEditorStub();
		cadastroEditor = new CadastroEditor(armazenamentoEditorStub, new GerenciadorEnvioEmailStub());
	}



	@Test
	void Dado_editor_valido_Quando_criar_Entao_retornar_editor_com_id() {
		Editor editorSalvo = cadastroEditor.criar(editor);
		assertEquals(1L, editorSalvo.getId());
		assertTrue(armazenamentoEditorStub.chamouSalvar);
	}



	@Test
	void Dado_editor_nulo_Quando_criar_Entao_lancar_NullPointerException() {
		assertThrows(NullPointerException.class, () -> cadastroEditor.criar(null));
		assertFalse(armazenamentoEditorStub.chamouSalvar);
	}
	
	
	@Test
	void Dado_editor_com_email_existente_Quando_criar_Entao_lancar_RegraNegocioException() {
        editor.setEmail("ro.existe@ro.ro");
        assertThrows(RegraNegocioException.class, () -> cadastroEditor.criar(editor));
	}
	

	@Test
	void Dado_editor_com_email_existente_Quando_criar_Entao_nao_salvar() {
        editor.setEmail("ro.existe@ro.ro");
		try {
			cadastroEditor.criar(editor);
		} catch (RegraNegocioException e) {
			// Exceção esperada, ignorá-la.
		}
        assertFalse(armazenamentoEditorStub.chamouSalvar);
	}
	
	

}
















