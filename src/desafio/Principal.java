package desafio;

public class Principal {
	public static void main(String[]args) {
		Cliente cliente = new Cliente("Maria Joana", "12345678901", "mariaj_gatinha@email.com");

        Produto notebook = new Produto("Notebook", 5, 3500.00);
        Produto mouse = new Produto("Mouse sem fio", 20, 80.00);

        Pedido pedido = new Pedido(cliente);

        pedido.adicionarItem(notebook, 2);
        pedido.adicionarItem(mouse, 3);

        System.out.println("-----------------------------------------------------------------------");
        
        pedido.adicionarItem(notebook, 10); 
        pedido.adicionarItem(mouse, -1);   
        
        System.out.println("-----------------------------------------------------------------------");
        
        pedido.exibirResumo();

        System.out.println("-----");
        System.out.println("Estoque restante de notebooks: " + notebook.getEstoque());
        System.out.println("Estoque restante de mouses: " + mouse.getEstoque());
    }

}
