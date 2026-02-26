package com.algaworks.junit.blog.negocio;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import com.algaworks.junit.blog.armazenamento.ArmazenamentoEditor;
import com.algaworks.junit.blog.exception.EditorNaoEncontradoException;
import com.algaworks.junit.blog.exception.RegraNegocioException;
import com.algaworks.junit.blog.modelo.Editor;
import com.algaworks.junit.blog.utilidade.EditorTestMother;




@ExtendWith(MockitoExtension.class)
@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class CadastroEditorComMockTest {

	@Mock
	ArmazenamentoEditor armazenamentoEditorMock;
	@Mock
	GerenciadorEnvioEmail gerenciadorEnvioEmailMock;
	@InjectMocks
	CadastroEditor cadastroEditorMockado; // Aqui o Mockito injeta os 2 mocks acima.

	@Captor
	ArgumentCaptor<Mensagem> mensagemArgumentCaptor;



	@Nested
	class CadastroEditorValido {
		@Spy
		Editor editor = EditorTestMother.umEditorNovo().build();
		//new Editor(null, "Habibi", "ha@ha.ha", BigDecimal.TEN, true);



		@BeforeEach
		void beforeEach() {
			Mockito.when(armazenamentoEditorMock.salvar(Mockito.any(Editor.class)))
					//.thenReturn(new Editor(1L, "Ronaldo", "ro@ro.ro", BigDecimal.TEN, true));
					.thenAnswer(invocacao -> {
						Editor editorPassado = invocacao.getArgument(0, Editor.class);
						editorPassado.setId(1L);
						// Simula dinamicidade do banco:
						if (editorPassado.getNome().equals("Ronaldo"))
							editorPassado.setId(2L);
						if (editorPassado.getNome().equals("Habibi"))
							editorPassado.setId(3L);
						return editorPassado;
					});
		}



		@Test
		void Dado_editor_valido_Quando_criar_Entao_retornar_editor_com_id() {
			Editor editorSalvo = cadastroEditorMockado.criar(editor);
			Assertions.assertEquals(3L, editorSalvo.getId());
		}



		@Test
		void Dado_editor_valido_Quando_criar_Entao_chamar_metodo_salvar_do_armazenamentoEditor() {
			cadastroEditorMockado.criar(editor);
			Mockito.verify(armazenamentoEditorMock, Mockito.times(1)).salvar(Mockito.eq(editor));
		}



		@Test
		void Dado_editor_valido_Quando_criar_e_lancar_exception_Entao_nao_chamar_envio_email() {
			// Forçando o mock a lançar uma exception quando salvar() for chamado.
			Mockito.when(armazenamentoEditorMock.salvar(editor)).thenThrow(new RuntimeException());
			assertAll("Verificações",
					() -> assertThrows(RuntimeException.class, () -> cadastroEditorMockado.criar(editor)),
					() -> Mockito.verify(gerenciadorEnvioEmailMock, Mockito.never()).enviarEmail(Mockito.any()));
		}



		@Test
		void Dado_editor_valido_Quando_cadastrar_Entao_enviar_email_com_destino_ao_editor() {
			// Movido para properties da classe com @Captor.
			//ArgumentCaptor<Mensagem> mensagemArgumentCaptor = ArgumentCaptor.forClass(Mensagem.class);

			Editor editorSalvo = cadastroEditorMockado.criar(editor);
			Mockito.verify(gerenciadorEnvioEmailMock).enviarEmail(mensagemArgumentCaptor.capture());
			Mensagem mensagemEnviada = mensagemArgumentCaptor.getValue();

			Assertions.assertEquals(editorSalvo.getEmail(), mensagemEnviada.getDestinatario());
		}



		@Test
		void Dado_editor_valido_Quando_cadastrar_Entao_verificar_o_endereco_email() {
			cadastroEditorMockado.criar(editor);
			Mockito.verify(editor, Mockito.atLeast(1)).getEmail();
		}



		@Test
		void Dado_editor_com_email_existente_Quando_cadastrar_Entao_lancar_exception() {
			Mockito.when(armazenamentoEditorMock.encontrarPorEmail("ha@ha.ha")).thenReturn(Optional.empty())
					.thenReturn(Optional.of(editor));

			Editor editorComEmailRepetido = EditorTestMother.umEditorNovo().build();
			//new Editor(null, "Ro", "ro@ro.ro", BigDecimal.TEN, true);
			cadastroEditorMockado.criar(editor);
			assertThrows(RegraNegocioException.class, () -> cadastroEditorMockado.criar(editorComEmailRepetido));
		}



		@Test
		void Dado_esitor_valido_Quando_cadastrar_Entao_enviar_email_apos_salvar() {
			/* Verificar se está chamando os métodos das dependências em ordem pré deterinada. */
			cadastroEditorMockado.criar(editor);
			InOrder inOrder = Mockito.inOrder(armazenamentoEditorMock, gerenciadorEnvioEmailMock);
			inOrder.verify(armazenamentoEditorMock, Mockito.times(1)).salvar(editor);
			inOrder.verify(gerenciadorEnvioEmailMock, Mockito.times(1)).enviarEmail(Mockito.any(Mensagem.class));
		}

	}



	@Nested
	class CadastroEditorNulo {

		@Test
		void Dado_editor_nulo_Quando_criar_Entao_lancar_NullPointerException() {
			Assertions.assertThrows(NullPointerException.class, () -> cadastroEditorMockado.criar(null));
			// assertFalse(armazenamentoEditorMock.chamouSalvar); // armazenamentoEditorMock não possui este atributo.
			Mockito.verify(armazenamentoEditorMock, Mockito.never()).salvar(Mockito.any());
			Mockito.verify(gerenciadorEnvioEmailMock, Mockito.never()).enviarEmail(Mockito.any());

		}
	}



	@Nested
	class EdicaoComEditorValido {
		@Spy
		Editor editor = EditorTestMother.umEditorExistente().comId(1L).comNome("Habibi").build();
		//new Editor(1L, "Habibi", "ro@ro.ro", BigDecimal.TEN, true);



		@BeforeEach
		void beforeEach() {
			Mockito.when(armazenamentoEditorMock.salvar(editor))
					.thenAnswer(invocacao -> invocacao.getArgument(0, Editor.class));
			Mockito.when(armazenamentoEditorMock.encontrarPorId(1L)).thenReturn(Optional.of(editor));
		}



		@Test
		void Dado_editor_valido_Quando_editar_Entao_alterar_editor_salvo() {
			Editor editorAlterado = EditorTestMother.umEditorExistente()
					.comId(1L)
					.comNome("Carol")
					.comEmail("ca@ca.ca")
					.comValorPagoPorPalavra(BigDecimal.ZERO)
					.comPremium(false)
					.build();
			//new Editor(1L, "Carol", "ca@ca.ca", BigDecimal.ZERO, false);

			cadastroEditorMockado.editar(editorAlterado);

			Mockito.verify(editor, Mockito.times(1)).atualizarComDados(editorAlterado);
			InOrder inOrder = Mockito.inOrder(editor, armazenamentoEditorMock);
			inOrder.verify(editor).atualizarComDados(editorAlterado);
			inOrder.verify(armazenamentoEditorMock).salvar(editor);

		}
	}



	@Nested
	class EdicapComEditorInexistente {
		Editor editor = EditorTestMother.umEditorComIdInexistente().build();
		//new Editor(99L, "Habibi", "ro@ro.ro", BigDecimal.TEN, true);



		@BeforeEach
		void beforeEach() {
			Mockito.when(armazenamentoEditorMock.encontrarPorId(99L)).thenReturn(Optional.empty());
		}



		@Test
		void Dado_editor_inesistente_Quando_editar_Entao_lancar_exception() {
			assertThrows(EditorNaoEncontradoException.class, () -> cadastroEditorMockado.editar(editor));
			Mockito.verify(armazenamentoEditorMock, Mockito.never()).salvar(Mockito.any(Editor.class));
		}

	}



	@Nested
	class CadastroEditorComEmailExistente {

		/*@Test
		void Dado_editor_com_email_ja_existente_Quando_criar_Entao_lancar_RegraNegocioException() {
			editor.setEmail("ro.existe@ro.ro");
			assertThrows(RegraNegocioException.class, () -> cadastroEditor.criar(editor));
		}*/

	}

}
