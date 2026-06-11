package maquinas;

public enum monedas {
	
	CINCO_CENT(0.05),
    DIEZ_CENT(0.10),
    VEINTE_CENT(0.20),
    CINCUENTA_CENT(0.50),
    UN_EURO(1.00),
    DOS_EUROS(2.00);
	
	// Atributo inmutable para almacenar el valor de la moneda
	
	private final double valor;
	
	// Constructor privado del enumerado
	
    monedas(double valor) {
        this.valor = valor;
    }

    // Getter para obtener el valor real
    
    public double getValor() {
        return valor;
    }
}
	
	


