package bd.entities;

public class Funcionario {

	private int cpf;
	private String nome;
	private String funcao;
	private String divisao;
	
	public Funcionario(int cpf, String nome, String funcao, String divisao) {
		super();
		this.cpf = cpf;
		this.nome = nome;
		this.funcao = funcao;
		this.divisao = divisao;
	}
	
	public int getCpf() {
		return cpf;
	}
	public void setCpf(int cpf) {
		this.cpf = cpf;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getFuncao() {
		return funcao;
	}
	
	public void setFuncao(String funcao) {
		this.funcao = funcao;
	}
	public String getDivisao() {
		return divisao;
	}
	public void setDivisao(String divisao) {
		this.divisao = divisao;
	}
	
}
