package desafio;

public class Cliente {
	private String nome;
	private String cpf;
	private String email;
	
	public Cliente(String nome, String cpf, String email) {
		setNome(nome);
		setCpf(cpf);
		setEmail(email);
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setNome(String nome) {
		if(nome != null && !nome.isEmpty()) {
			this.nome = nome;
		}else {
			System.out.println("Nome invalido!");
		}
	}
	
	public String getCpf() {
		return cpf;
	}
	
	public void setCpf(String cpf) {
		if (cpf != null && cpf.length() == 11) {
			this.cpf = cpf;
		}else {
			System.out.println("CPF invalido!");
		}
	}
	
	public String email() {
		return email;
	}
	
	public void setEmail(String email) {
		if (email != null && email.contains("@")) {
			this.email = email;
		}else {
			System.out.println("E-mail invalido");
		}
	}
}
