package desafio;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
	private Cliente cliente;
	private List<ItemPedido> itens;
	private double valorTotal;
	
	public Pedido(Cliente cliente) {
		if(cliente != null) {
			this.cliente = cliente;
		}else {
			System.out.println("Pedido precisa de um cliente valido!");
		}
		this.itens = new ArrayList<>();
		this.valorTotal = 0;
		}
	
	public Cliente getCliente() {
		return cliente;
	}
	
	public double getValor() {
		return 	valorTotal;
	}
	
	public List<ItemPedido> getItens() {
        return itens;
    }
	
	public void adicionarItem(Produto produto, int quantidade) {
        if (produto == null) {
            System.out.println("Produto inválido!");
            return;
        }
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida! Deve ser maior que zero.");
            return;
        }

        boolean baixaRealizada = produto.baixarEstoque(quantidade);

        if (baixaRealizada) {
            double subtotal = produto.getPreco() * quantidade;
            itens.add(new ItemPedido(produto, quantidade, subtotal));
            valorTotal += subtotal;
            System.out.println(quantidade + "x \"" + produto.getNome()
                    + "\" adicionado(s) ao pedido. Subtotal: R$ " + subtotal);
        }
    }
	
	public void exibirResumo() {
        System.out.println("===== Resumo do Pedido =====");
        System.out.println("Cliente: " + cliente.getNome());
        System.out.println("Itens:");
        for (ItemPedido item : itens) {
            System.out.println("- " + item.getQuantidade() + "x " + item.getProduto().getNome()
                    + " (R$ " + item.getProduto().getPreco() + " cada) = R$ " + item.getSubtotal());
        }
        System.out.println("Valor total: R$ " + valorTotal);
        System.out.println("=============================");
    }
	
	private static class ItemPedido {
        private Produto produto;
        private int quantidade;
        private double subtotal;

        public ItemPedido(Produto produto, int quantidade, double subtotal) {
            this.produto = produto;
            this.quantidade = quantidade;
            this.subtotal = subtotal;
        }

        public Produto getProduto() {
            return produto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public double getSubtotal() {
            return subtotal;
        }
    }
}

