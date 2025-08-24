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
	
	 public static Especie fromString(String valor) {
	        for (Especie e : Especie.values()) {
	            if (e.getValor().equalsIgnoreCase(valor)) {
	                return e;
	            }
	        }
	        throw new IllegalArgumentException("Valor inválido para Especie: " + valor);
	    }
}
