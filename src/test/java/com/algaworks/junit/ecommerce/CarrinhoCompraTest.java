package com.algaworks.junit.ecommerce;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;




class CarrinhoCompraTest {

	static private Cliente cliente;
	static private CarrinhoCompra carrinhoTeste;
	static private Produto produto1;
	static private Produto produto2;
	static private Produto produto3;
	static private Produto produto4;
	static private ItemCarrinhoCompra itemEsperado1;
	static private ItemCarrinhoCompra itemEsperado2;
	static private ItemCarrinhoCompra itemEsperado3;
	static private List<ItemCarrinhoCompra> itensEsperados;



	@BeforeAll
	static void beforeAll() {
		cliente = new Cliente(1L, "João da Silva");

		produto1 = new Produto(1L, "Caneta", "Descrição da caneta", BigDecimal.valueOf(10.00));
		produto2 = new Produto(2L, "Mouse", "Descrição do mouse", BigDecimal.valueOf(20.00));
		produto3 = new Produto(3L, "Laptop", "Descrição do laptop", BigDecimal.valueOf(1000.00));
		produto4 = new Produto(4L, "Monitor", "Descrição do monitor", BigDecimal.valueOf(500.00));
	}



	@Nested
	@DisplayName("Dado carrinho com 3 itens")
	class DadoCarrinhoCom3Itens {

		@BeforeEach
		void beforeEach() {
			carrinhoTeste = new CarrinhoCompra(cliente);
			carrinhoTeste.adicionarProduto(produto1, 10);
			carrinhoTeste.adicionarProduto(produto2, 5);
			carrinhoTeste.adicionarProduto(produto3, 1);

			itemEsperado1 = new ItemCarrinhoCompra(produto1, 10);
			itemEsperado2 = new ItemCarrinhoCompra(produto2, 5);
			itemEsperado3 = new ItemCarrinhoCompra(produto3, 1);
			itensEsperados = new ArrayList<>();
			itensEsperados.add(itemEsperado1);
			itensEsperados.add(itemEsperado2);
			itensEsperados.add(itemEsperado3);
		}



		@Nested
		@DisplayName("Quando recuperar a lista de itens")
		class QuandoRecuperarAListaDeItens {

			@Test
			@DisplayName("Então retornar lista de itens igual do objeto carrinho de compra")
			void entaoRetornarListaDeItensIgualDoObjetoCarrinhoDeCompra() {
				assertEquals(itensEsperados, carrinhoTeste.getItens(),
						"Lista de itens do carrinho deve ser igual a lista esperada");
			}
		}



		@Nested
		@DisplayName("Quando remover um produto existente do carrinho")
		class QuandoRemoverUmProdutoExistenteDoCarrinho {

			@Test
			@DisplayName("Então não conter o produto na lista de itens")
			void entaoNaoConterOProdutoNaListaDeItens() {
				itensEsperados = new ArrayList<>();
				itensEsperados.add(itemEsperado1);
				itensEsperados.add(itemEsperado2);

				carrinhoTeste.removerProduto(produto3);
				assertEquals(itensEsperados, carrinhoTeste.getItens(),
						"Lista de itens do carrinho deve ser igual a lista esperada após remoção");
			}
		}



		@Nested
		@DisplayName("Quando remover um produto inexistente do carrinho")
		class QuandoRemoverUmProdutoInexistenteDoCarrinho {

			@Test
			@DisplayName("Então lançar IllegalArgumentException")
			void entaolancarIllegalArgumentException() {
				assertThrows(IllegalArgumentException.class, () -> carrinhoTeste.removerProduto(produto4),
						"Deve lançar IllegalArgumentException ao remover produto inexistente do carrinho");
			}
		}



		@Nested
		@DisplayName("Quando aumentar na quantidade do produto existente")
		class QuandoAumentarNaQuantidadeDoProdutoExistente {

			@BeforeEach
			void beforeEachAumentar() {
				carrinhoTeste.aumentarQuantidadeProduto(produto1);

				itemEsperado1 = new ItemCarrinhoCompra(produto1, 11); // Aumento de 1 na quantidade.
				itemEsperado2 = new ItemCarrinhoCompra(produto2, 5);
				itemEsperado3 = new ItemCarrinhoCompra(produto3, 1);
				itensEsperados = new ArrayList<>();
				itensEsperados.add(itemEsperado1);
				itensEsperados.add(itemEsperado2);
				itensEsperados.add(itemEsperado3);
			}



			@Test
			@DisplayName("Então aumentar um somente na quantidade original do produto passado")
			void entaoAumentarUmSomenteNaQuantidadeOriginalDoProdutoPassado() {
				assertEquals(itensEsperados, carrinhoTeste.getItens(),
						"Lista de itens do carrinho deve ser igual a lista esperada após aumento de quantidade");
			}
		}



		@Nested
		@DisplayName("Quando aumentar na quantidade do produto inexistente")
		class QuandoAumentarNaQuantidadeDoProdutoInexistente {

			@Test
			@DisplayName("Então lançar IllegalArgumentException")
			void entaolancarIllegalArgumentException() {
				assertThrows(IllegalArgumentException.class, () -> carrinhoTeste.aumentarQuantidadeProduto(produto4));
			}
		}



		@Nested
		@DisplayName("Quando diminuir na quantidade do produto existente")
		class QuandoDiminuirNaQuantidadeDoProdutoExistente {

			@BeforeEach
			void beforeEachAumentar() {
				carrinhoTeste.diminuirQuantidadeProduto(produto2);

				itemEsperado1 = new ItemCarrinhoCompra(produto1, 10);
				itemEsperado2 = new ItemCarrinhoCompra(produto2, 4); // Diminuido 1 na quantidade.
				itemEsperado3 = new ItemCarrinhoCompra(produto3, 1);
				itensEsperados = new ArrayList<>();
				itensEsperados.add(itemEsperado1);
				itensEsperados.add(itemEsperado2);
				itensEsperados.add(itemEsperado3);
			}



			@Test
			@DisplayName("Então diminuir um somente na quantidade original do produto passado")
			void entaoDiminuirUmSomenteNaQuantidadeOriginalDoProdutoPassado() {
				assertEquals(itensEsperados, carrinhoTeste.getItens(),
						"Lista de itens do carrinho deve ser igual a lista esperada após aumento de quantidade");
			}
		}



		@Nested
		@DisplayName("Quando diminuir na quantidade do produto inexistente")
		class QuandoDiminuirNaQuantidadeDoProdutoInexistente {

			@Test
			@DisplayName("Então lançar IllegalArgumentException")
			void entaolancarIllegalArgumentException() {
				assertThrows(IllegalArgumentException.class, () -> carrinhoTeste.diminuirQuantidadeProduto(produto4));
			}
		}



		@Nested
		@DisplayName("Quando recuperar valor total")
		class QuandoRecuperarValorTotal {

			@Test
			@DisplayName("Então retornar valor da soma dos itens")
			void entaoRetornarValorDaSomaDosItens() {
				BigDecimal valorTotalEsperado = BigDecimal.valueOf(10.00).multiply(BigDecimal.valueOf(10)) // produto1
						.add(BigDecimal.valueOf(20.00).multiply(BigDecimal.valueOf(5))) // produto2
						.add(BigDecimal.valueOf(1000.00).multiply(BigDecimal.valueOf(1))); // produto3

				assertEquals(valorTotalEsperado, carrinhoTeste.getValorTotal(),
						"Valor total do carrinho deve ser igual ao valor esperado");
			}
		}



		@Nested
		@DisplayName("Quando recuperar quantidade total de produtos")
		class QuandoRecuperarQuantidadeTotalDeProdutos {

			@Test
			@DisplayName("Então retornar a soma das quantidades dos itens")
			void entaoRetornarASomaDasQuantidadesDosItens() {
				assertEquals(16, carrinhoTeste.getQuantidadeTotalDeProdutos(),
						"Quantidade total de produtos do carrinho deve ser igual a soma das quantidades dos itens");
			}
		}



		@Nested
		@DisplayName("Quando esvaziar itens do carrinho")
		class QuandoEsvaziarItensDoCarrionho {

			@Test
			@DisplayName("Então deixar lista de itens vazia")
			void entaoDeixarListaDeItensVazia() {
				carrinhoTeste.esvaziar();
				assertEquals(0, carrinhoTeste.getItens().size(),
						"Lista de itens do carrinho deve estar vazia após esvaziar");
			}
		}

	}



	@Nested
	@DisplayName("Dado carrinho vazio")
	class DadoCarrinhoComVazio {

		@BeforeEach
		void beforeEachCarrinho() {
			carrinhoTeste = new CarrinhoCompra(cliente);
		}



		@Nested
		@DisplayName("Quando recuperar a lista de itens")
		class QuandoRecuperarAListaDeItens {

			@Test
			@DisplayName("Então retornar lista de itens vazia")
			void entaoRetornarListaDeItensVazia() {
				assertEquals(0, carrinhoTeste.getItens().size(), "Lista de itens do carrinho deve estar vazia");
			}
		}



		@Nested
		@DisplayName("Quando adicionar um produto")
		class QuandoAdicionarUmProduto {

			@BeforeEach
			void beforeEachAdicionarProduto() {
				carrinhoTeste.adicionarProduto(produto1, 2);
			}



			@Test
			@DisplayName("Então constar somente o produto na lista de itens")
			void entaoConstarSomenteOProdutoNaListaDeItens() {

				ItemCarrinhoCompra itemEsperado = new ItemCarrinhoCompra(produto1, 2);
				assertAll(
						() -> assertEquals(1, carrinhoTeste.getItens().size(),
								"Lista de itens do carrinho deve conter 1 item"),
						() -> assertEquals(itemEsperado, carrinhoTeste.getItens().get(0),
								"Item do carrinho deve ser igual ao item esperado"));
			}
		}



		@Nested
		@DisplayName("Quando remover um produto do carrinho vazio")
		class QuandoRemoverUmProdutoDoCarrinhoVazio {

			@Test
			@DisplayName("Então lançar IllegalArgumentException")
			void entaoLancarIllegalArgumentException() {
				assertThrows(IllegalArgumentException.class, () -> carrinhoTeste.removerProduto(produto3),
						"Deve lançar IllegalArgumentException ao remover produto de carrinho vazio");
			}
		}



		@Nested
		@DisplayName("Quando aumentar na quantidade de um produto")
		class QuandoAumentarNaQuantidadeDeUmProduto {

			@Test
			@DisplayName("Então lançar RuntimeException")
			void entaoLancarRuntimeException() {
				assertThrows(RuntimeException.class, () -> carrinhoTeste.aumentarQuantidadeProduto(produto1),
						"Deve lançar RuntimeException ao aumentar quantidade de produto em carrinho vazio");
			}
		}



		@Nested
		@DisplayName("Quando diminuir na quantidade de um produto")
		class QuandoDiminuirNaQuantidadeDeUmProduto {

			@Test
			@DisplayName("Então lançar RuntimeException")
			void entaoLancarRuntimeException() {
				assertThrows(RuntimeException.class, () -> carrinhoTeste.diminuirQuantidadeProduto(produto1),
						"Deve lançar RuntimeException ao diminuir quantidade de produto em carrinho vazio");
			}
		}



		@Nested
		@DisplayName("Quando recuperar valor total")
		class QuandoRecuperarValorTotal {

			@Test
			@DisplayName("Então retornar valor zero")
			void entaoRetornarValorZero() {
				BigDecimal valorTotalEsperado = BigDecimal.ZERO;

				assertEquals(valorTotalEsperado, carrinhoTeste.getValorTotal(),
						"Valor total do carrinho vazio deve ser zero");

			}
		}



		@Nested
		@DisplayName("Quando recuperar quantidade total de produtos")
		class QuandoRecuperarQuantidadeTotalDeProdutos {

			@Test
			@DisplayName("Então retornar zero")
			void entaoRetornarZero() {
				assertEquals(0, carrinhoTeste.getQuantidadeTotalDeProdutos(),
						"Quantidade total de produtos do carrinho deve ser igual a soma das quantidades dos itens");
			}
		}
		
		@Nested
		@DisplayName("Quando esvaziar itens do carrinho")
		class QuandoEsvaziarItensDoCarrionho {

			@Test
			@DisplayName("Então deixar lista de itens vazia")
			void entaoDeixarListaDeItensVazia() {
				carrinhoTeste.esvaziar();
				assertEquals(0, carrinhoTeste.getItens().size(),
						"Lista de itens do carrinho deve estar vazia após esvaziar");
			}
		}

	}

}
