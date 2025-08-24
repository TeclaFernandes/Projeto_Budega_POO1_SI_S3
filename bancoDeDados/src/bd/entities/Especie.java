package bd.entities;

public enum Especie {
	ALIMENTO("Alimento"),
	ELETRONICO("Eletronico"),
	VESTIMENTA("Vestimenta"),
	BEBIDA("Bebida"),
	UTENSILIO("Utensilio");
	
	private final String valor;
	
	Especie(String valor) {
		this.valor = valor;
	}
	
	String getValor() {
		return valor;
	}
}
