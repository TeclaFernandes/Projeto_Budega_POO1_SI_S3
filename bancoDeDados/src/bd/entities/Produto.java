package bd.entities;

import java.time.LocalDate;

public class Produto {

    private LocalDate data_de_entrada;
    private LocalDate data_de_validade;
    private Especie especie;       // Enum Especie
    private String nome;
    private float preco;

    /* Chave estrangeira fornecedor(documento) */
    private String cod_fornecedor;

    public Produto(LocalDate data_de_entrada, LocalDate data_de_validade, Especie especie, String nome, float preco,
                   String codFornecedor) {
        this.data_de_entrada = data_de_entrada;
        this.data_de_validade = data_de_validade;
        this.especie = especie;
        this.nome = nome;
        this.preco = preco;
        this.cod_fornecedor = codFornecedor;
    }

    public Produto(LocalDate data_de_validade, Especie especie, String nome, float preco, String cod_fornecedor) {
        this.data_de_entrada = LocalDate.now();
        this.data_de_validade = data_de_validade;
        this.especie = especie;
        this.nome = nome;
        this.preco = preco;
        this.cod_fornecedor = cod_fornecedor;
    }
    
    public Produto(String nome) {
    	this.nome = nome;
    	
    }

    public LocalDate getData_de_entrada() { return data_de_entrada; }
    public void setData_de_entrada(LocalDate data_de_entrada) { this.data_de_entrada = data_de_entrada; }

    public LocalDate getData_de_validade() { return data_de_validade; }
    public void setData_de_validade(LocalDate data_de_validade) { this.data_de_validade = data_de_validade; }

    public String getEspecie() { return especie.getValor(); }
    public void setEspecie(Especie especie) { this.especie = especie; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public float getPreco() { return preco; }
    public void setPreco(float preco) { this.preco = preco; }

    public String getCod_fornecedor() { return cod_fornecedor; }
    public void setCod_fornecedor(String cod_fornecedor) { this.cod_fornecedor = cod_fornecedor; }
}
