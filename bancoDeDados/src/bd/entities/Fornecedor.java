package bd.entities;

public class Fornecedor {

	private String documento;
	private String nome;
	private String divisao;
	
	public Fornecedor(String documento, String nome, String divisao) {
		super();
		this.documento = documento;
		this.nome = nome;
		this.divisao = divisao;
	}
	
	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getDivisao() {
		return divisao;
	}
	public void setDivisao(String divisao) {
		this.divisao = divisao;
	}
	
}
