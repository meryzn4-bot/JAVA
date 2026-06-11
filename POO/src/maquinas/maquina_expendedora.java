package maquinas;

import maquinas.Producto;
import maquinas.monedas;

public class maquina_expendedora {

	// El producto es final porque "no cambia una vez establecido"
    private final Producto producto;
    private int stock;
    private double acumulado;
    private double insertado;
	
    //constructor 1 
    
	public maquina_expendedora(Producto producto, int stockInicial) {
		
		this.producto = producto ;
		this.stock = stockInicial;
		this.acumulado =0.0;
		this.insertado = 0.0;
		
		
	}
	
	
	// Segundo constructor (Sobrecarga): omite el stock y usa 10 por defecto
    public maquina_expendedora(Producto producto) {
        this(producto, 10); // Llama al constructor principal
    }
    
    //funcionalidades
    
    
 // Insertar dinero usando argumentos variables (varargs)
    public double insertarDinero(monedas... monedas) {
        double totalInsertadoEnLlamada = 0.0;
        for (monedas m : monedas) {
            totalInsertadoEnLlamada += m.getValor();
        }
        this.insertado += totalInsertadoEnLlamada;
        return totalInsertadoEnLlamada;
    }
    
 // Devolver dinero
    public double devolverDinero() {
        double dineroADevolver = this.insertado;
        this.insertado = 0.0;
        return dineroADevolver;
    }
    
 // Operación de Compra
    public boolean comprar() {
        if (this.stock > 0 && this.insertado >= this.producto.precio()) {
            this.stock--;
            this.acumulado += this.insertado;
            this.insertado = 0.0; // El dinero insertado se procesa por completo
            return true;
        }
        return false;
    }
    
    
    
    
	
	public Producto getProducto() {
		return producto;
	}

	public void setProducto(Producto producto) {
		this.producto = producto;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public double getAcumulado() {
		return acumulado;
	}

	public void setAcumulado(double acumulado) {
		this.acumulado = acumulado;
	}



	// Método toString para auditar el estado de la máquina

	@Override
	public String toString() {
		return String.format(
	            "Maquina [Producto: %s | Precio: %.2f€ | Stock: %d | Recaudación: %.2f€ | Insertado: %.2f€]",
	            producto.nombre(), producto.precio(), stock, acumulado, insertado);
	}

	
	

     
	
	
	
	

}
