package desafio;

public class Produto {
	private String nome;
	private int estoque;
	private double preco;
	
	public Produto(String nome, int estoque, double preco) {
		setNome(nome);
		setEstoque(estoque);
		setPreco(preco);
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		if (nome != null && !nome.isEmpty()) {
			this.nome = nome;
		}else {
			System.out.println("Nome invalido!");
		}
	}
	
	public int getEstoque() {
		return estoque;
	}
	
	public void setEstoque(int estoque) {
		if (estoque >= 0) {
			this.estoque = estoque;
		}else {
			System.out.println("Quantidade no estoque não pode ser negativa!");
		}
	}
	
	public double getPreco() {
		return preco;
	}
	
	public void setPreco(double preco) {
		if(preco > 0) {
			this.preco = preco;
		}else {
			System.out.println("Preço não pode ser menor ou igual a ZERO");
		}
	}
	
	public boolean baixarEstoque(int qntd) {
		if (qntd <= 0) {
			System.out.println("Quantidade para baixa invalida!");
			return false;
		}
		
		if (qntd > estoque) {
			System.out.println("Estoque insuficiente de \"" + nome + "\"! Disponível: " + estoque);
			return false;
		}
		estoque -= qntd;
		return true;
	}
	
	public void reporEstoque(int qntd) {
		if (qntd > 0) {
			estoque += qntd;
		}else {
			System.out.println("Quantidade de reposição invalida!");
		}
	}
}
