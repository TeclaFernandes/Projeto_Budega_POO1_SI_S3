package bd.entities;

public class Cliente {
	
	
	private int documento;
	private String nome;
	
	
	public Cliente(int documento, String nome) {
		this.documento = documento;
		this.nome = nome;
	}
	
	public int getDocumento() {
		return documento;
	}
	public void setDocumento(int documento) {
		this.documento = documento;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	
}
