package bd.entities;

public class Venda {
	
	/* Chave estrangeira cliente(documento) */
	private int cod_cliente;
	/* Chave estrangeira funcionario(cpf) */
	private int cod_funcionario;
	
	public Venda(int cod_cliente, int cod_funcionario) {
		this.cod_cliente = cod_cliente;
		this.cod_funcionario = cod_funcionario;
	}

	public int getCod_cliente() {
		return cod_cliente;
	}

	public void setCod_cliente(int cod_cliente) {
		this.cod_cliente = cod_cliente;
	}

	public int getCod_funcionario() {
		return cod_funcionario;
	}

	public void setCod_funcionario(int cod_funcionario) {
		this.cod_funcionario = cod_funcionario;
	}
	
	
	
}
