package bd.entities;

public class ProdutoVenda {
	
	// Chaves estrangeiras
	private int cod_venda;
	private int cod_produto;
	
	public ProdutoVenda(int cod_venda, int cod_produto) {
		super();
		this.cod_venda = cod_venda;
		this.cod_produto = cod_produto;
	}
	
	public int getCod_venda() {
		return cod_venda;
	}
	public void setCod_venda(int cod_venda) {
		this.cod_venda = cod_venda;
	}
	public int getCod_produto() {
		return cod_produto;
	}
	public void setCod_produto(int cod_produto) {
		this.cod_produto = cod_produto;
	}
	
	

}
