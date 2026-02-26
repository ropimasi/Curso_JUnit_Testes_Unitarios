package com.algaworks.junit.blog.negocio;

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
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import com.algaworks.junit.blog.modelo.Editor;
import com.algaworks.junit.blog.modelo.Ganhos;
import com.algaworks.junit.blog.modelo.Notificacao;
import com.algaworks.junit.blog.modelo.Post;
import com.algaworks.junit.blog.utilidade.PostTestMother;




@ExtendWith(MockitoExtension.class)
@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
public class CadastroPostMockingTest {

	@Mock
	ArmazenamentoPostMock armazenamentoPostMock;
	@Mock
	GerenciadorNotificacaoMock gerenciadorNotificacaoMock;
	@Mock
	CalculadoraGanhos calculadoraGanhosMock;
	@InjectMocks
	CadastroPost cadastroPostMockado; // Aqui o Mockito injeta os 3 mocks acima.

	@Spy
	Post post1 = PostTestMother.umPostNovo().build();
	//new Post("Sobre Java", "Conteúdo do post sobre Java", new Editor("Ronaldo", "ro@ro.ro", BigDecimal.TEN, true), true, true);

	@Spy
	Post post2 = PostTestMother.umPostNovo().comTitulo("Sobre dança").comConteudo("Conteúdo do post sobre dança")
			.comAutor(Editor.builder().comNome("Carol").comEmail("ca@ca.ca").comValorPagoPorPalavra(BigDecimal.TEN)
					.comPremium(true).build())
			.comPago(false).comPublicado(false).build();
	//new Post("Sobre dança", "Conteúdo do post sobre dança", new Editor("Carol", "ca@ca.ca", BigDecimal.TEN, true), false, false);



	@Nested
	class DadoPostValido {

		@BeforeEach
		void beforeEach() {
			Mockito.when(armazenamentoPostMock.salvar(Mockito.any(Post.class))).thenAnswer(invocacao -> {
				Post postPassado = invocacao.getArgument(0, Post.class);
				if (postPassado.getTitulo().equals("Sobre Java"))
					postPassado.setId(1L);
				if (postPassado.getTitulo().equals("Sobre dança"))
					postPassado.setId(2L);
				return postPassado;
			});
		}



		@Nested
		class CriarPost { // Testes de criação de Post.

			@Test
			void Dado_post_valido_Quando_criar_Entao_retornar_post_com_id() {
				Post postSalvo = cadastroPostMockado.criar(post2);
				Assertions.assertEquals(2L, postSalvo.getId());
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_chamar_metodo_salvar_do_armazenamentoPost() {
				cadastroPostMockado.criar(post1);
				Mockito.verify(armazenamentoPostMock, Mockito.times(1)).salvar(Mockito.eq(post1));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_chamar_metodo_enviar_do_gerenciadorNotificacao() {
				cadastroPostMockado.criar(post1);
				Mockito.verify(gerenciadorNotificacaoMock, Mockito.times(1)).enviar(Mockito.any(Notificacao.class));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_chamar_metodo_calcular_do_calculadoraGanhos() {
				Post postSalvo = cadastroPostMockado.criar(post1);
				Mockito.verify(calculadoraGanhosMock, Mockito.times(1)).calcular(Mockito.eq(postSalvo));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_retornar_post_com_ganhos() {
				// Forçar um objeto Ganho fictícios para o post1.
				Mockito.when(calculadoraGanhosMock.calcular(post1))
						.thenReturn(new Ganhos(BigDecimal.TEN, 5, BigDecimal.valueOf(50.00)));

				Post postSalvo = cadastroPostMockado.criar(post1);

				Assertions.assertAll("Verificações da instanciação de Ganho",
						() -> Mockito.verify(post1, Mockito.times(1)).setGanhos(Mockito.any(Ganhos.class)),
						() -> Assertions.assertNotNull(postSalvo.getGanhos()));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_retornar_post_com_ganhos_calculados_corretamente() {
				// Forçar ganhos fictícios: 50.00 para o post1.
				Mockito.when(calculadoraGanhosMock.calcular(post1))
						.thenReturn(new Ganhos(BigDecimal.TEN, 5, BigDecimal.valueOf(50.00)));

				Post postSalvo = cadastroPostMockado.criar(post1);

				Assertions.assertAll(() -> Mockito.verify(post1, Mockito.times(1)).setGanhos(Mockito.any(Ganhos.class)),
						() -> Assertions.assertEquals(BigDecimal.valueOf(50.00),
								postSalvo.getGanhos().getTotalGanho()));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_retornar_post_com_slug() {
				String SLUG_ESPERADA = "sobre-java-123456";

				// Forçar slug fictiício: "sobre-java-123456" para o post1.
				Mockito.when(armazenamentoPostMock.salvar(post1)).thenAnswer(invocacao -> {
					Post postPassado = invocacao.getArgument(0, Post.class);
					postPassado.setSlug(SLUG_ESPERADA);
					return postPassado;
				});

				Post postSalvo = cadastroPostMockado.criar(post1);

				Assertions.assertAll(() -> Mockito.verify(post1, Mockito.times(1)).setSlug(SLUG_ESPERADA),
						() -> Assertions.assertEquals(SLUG_ESPERADA, postSalvo.getSlug()));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_chamar_metodo_enviarNotificacao() {
				cadastroPostMockado.criar(post1);
				Mockito.verify(gerenciadorNotificacaoMock, Mockito.times(1)).enviar(Mockito.any(Notificacao.class));
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_enviar_notificacao_com_conteudo_correto() {
				String CONTEUDO_ESPERADO_NOTIFICACAO = "Novo post criado -> " + post1.getTitulo();
				ArgumentCaptor<Notificacao> notificacaoArgumentCaptor = ArgumentCaptor.forClass(Notificacao.class);

				cadastroPostMockado.criar(post1);

				Mockito.verify(gerenciadorNotificacaoMock).enviar(notificacaoArgumentCaptor.capture());
				Notificacao notificacaoEnviada = notificacaoArgumentCaptor.getValue();

				Assertions.assertEquals(CONTEUDO_ESPERADO_NOTIFICACAO, notificacaoEnviada.getConteudo());
			}



			@Test
			void Dado_post_valido_Quando_criar_Entao_primeiro_salvar_depois_enviarNotificacao() {
				// Arrange.
				InOrder inOrder = Mockito.inOrder(armazenamentoPostMock, gerenciadorNotificacaoMock);

				// Action.
				cadastroPostMockado.criar(post1);

				// Assertion.
				inOrder.verify(armazenamentoPostMock).salvar(Mockito.eq(post1));
				inOrder.verify(gerenciadorNotificacaoMock).enviar(Mockito.any(Notificacao.class));
			}

		}



		@Nested
		class EditarPost { // Testes de editação de Post.

			@Test
			void Dado_post_valido_Quando_editar_Entao_chamar_metodo_salvar_do_armazenamentoPost() {
				// Arrange.
				Post postCriado = cadastroPostMockado.criar(post1);

				Post postComNovosDados = PostTestMother.umPostExistente().comId(postCriado.getId())
						.comTitulo("Novo título do post sobre Java").comConteudo("Novo conteúdo do post sobre Java")
						.comAutor(post1.getAutor()).comPago(false).comPublicado(false).build();
				//new Post("Novo título do post sobre Java", "Novo conteúdo do post sobre Java", post1.getAutor(), false, false);
				// Definir o ID do post criado, para tomar lugar do post a ser editado.
				//postComNovosDados.setId(postCriado.getId());

				Mockito.when(armazenamentoPostMock.encontrarPorId(postCriado.getId()))
						.thenReturn(Optional.of(postCriado));

				// Action.
				cadastroPostMockado.editar(postComNovosDados);

				// Assertion.
				// Verifica que o método salvar foi chamado ao menos 2 vezes: 1 vez na criação e 1 vez na edição.
				Mockito.verify(armazenamentoPostMock, Mockito.atLeast(2)).salvar(Mockito.any(Post.class));
			}



			@Test
			void Dado_post_valido_Quando_editar_Entao_alterar_dados_do_post() {
				// Arrange.
				Post postCriado = cadastroPostMockado.criar(post1);

				Mockito.when(armazenamentoPostMock.encontrarPorId(postCriado.getId()))
						.thenReturn(Optional.of(postCriado));

				Post postComNovosDados = PostTestMother.umPostExistente().comId(postCriado.getId())
						.comTitulo("Novo título do post sobre Java").comConteudo("Novo conteúdo do post sobre Java")
						.comAutor(post1.getAutor()).comPago(false).comPublicado(false).build();
				//new Post("Novo título do post sobre Java", "Novo conteúdo do post sobre Java", post1.getAutor(), false, false);
				//postComNovosDados.setId(postCriado.getId());

				// Action.
				Post postEditado = cadastroPostMockado.editar(postComNovosDados);

				// Assertion.
				Assertions.assertAll("Verificações pós edição do post",
						() -> Assertions.assertEquals("Novo título do post sobre Java", postEditado.getTitulo()),
						() -> Assertions.assertEquals("Novo conteúdo do post sobre Java", postEditado.getConteudo()),
						() -> Assertions.assertFalse(postEditado.isPublicado()),
						() -> Assertions.assertFalse(postEditado.isPago()));
			}



			// Testar se os ganhos são calculados primeiro, e depois o post é salvo.
			@Test
			void Dado_post_valido_Quando_editar_Entao_primeiro_calcular_ganhos_depois_salvar_post() {
				// Arrange.
				Post postCriado = cadastroPostMockado.criar(post1);
				postCriado.setId(1L); // Definir ID para o post1 para poder editá-lo.

				Mockito.when(armazenamentoPostMock.encontrarPorId(postCriado.getId()))
						.thenReturn(Optional.of(postCriado));

				InOrder inOrder = Mockito.inOrder(calculadoraGanhosMock, armazenamentoPostMock);

				// Action.
				cadastroPostMockado.editar(postCriado);

				// Assertion.
				inOrder.verify(calculadoraGanhosMock).calcular(Mockito.eq(postCriado));
				inOrder.verify(armazenamentoPostMock).salvar(Mockito.eq(postCriado));
			}

		}



		@Nested
		class RemoverPost { // Testes de remoção de Post.
			@Test
			void Dado_post_valido_Quando_remover_Entao_chamar_metodo_remover_do_armazenamentoPost() {
				// Arrange.
				Post post = cadastroPostMockado.criar(post2); // Conteerá id 2l.
				Mockito.when(armazenamentoPostMock.encontrarPorId(post.getId())).thenReturn(Optional.of(post));

				// Action.
				cadastroPostMockado.remover(2l);

				// Assertion.
				Mockito.verify(armazenamentoPostMock, Mockito.times(1)).remover(Mockito.eq(2l));
			}

		}

	}



	@Nested
	class DadoPostNulo {

		// Testes de criar Post.
		@Test
		void Dado_post_nulo_Quando_criar_Entao_lancar_NullPointerException() {
			Assertions.assertThrows(NullPointerException.class, () -> cadastroPostMockado.criar(null));
		}



		@Test
		void Dado_post_nulo_Quando_criar_Entao_nao_chamar_metodo_salvar_do_armazenamentoPost() {
			try {
				cadastroPostMockado.criar(null);
			} catch (NullPointerException e) {
				// Exceção esperada, ignorá-la.            	
			}
			Mockito.verify(armazenamentoPostMock, Mockito.never()).salvar(Mockito.any(Post.class));
		}



		@Test
		void Dado_post_nulo_Quando_criar_Entao_nao_chamar_metodo_enviar_do_gerenciadorNotificacao() {
			try {
				cadastroPostMockado.criar(null);
			} catch (NullPointerException e) {
				// Exceção esperada, ignorá-la.            	
			}
			Mockito.verify(gerenciadorNotificacaoMock, Mockito.never()).enviar(Mockito.any());
		}



		// Testes de editar Post.
		@Test
		void Dado_post_nulo_Quando_editar_Entao_lancar_NullPointerException() {
			Assertions.assertThrows(NullPointerException.class, () -> cadastroPostMockado.editar(null));
		}



		@Test
		void Dado_post_nulo_Quando_editar_Entao_nao_chamar_metodo_salvar_do_armazenamentoPost() {
			try {
				cadastroPostMockado.editar(null);
			} catch (Exception e) {
				// Exceção esperada, ignorá-la.
			}
			Mockito.verify(armazenamentoPostMock, Mockito.never()).salvar(Mockito.any(Post.class));
		}



		// Testes de remover Post.
		@Test
		void Dado_postId_nulo_Quando_remover_Entao_lancar_NullPointerException() {
			Assertions.assertThrows(NullPointerException.class, () -> cadastroPostMockado.remover(null));
		}



		@Test
		void Dado_postId_nulo_Quando_remover_Entao_nao_chamar_metodo_remover_do_armazenamentoPost() {
			try {
				cadastroPostMockado.remover(null);
			} catch (Exception e) {
				// Exceção esperada, ignorá-la.
			}
			Mockito.verify(armazenamentoPostMock, Mockito.never()).remover(Mockito.anyLong());
		}

	}

}

//.
//.
//.
//.
//.
//.
//.
//.
//.
//.
//.
//.
//.
//.
//.
