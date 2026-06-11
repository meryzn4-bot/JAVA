package maquinas;

public record Producto(String nombre,double precio) {
	

	
		// Opcional: Validación compacta para evitar precios negativos
	    public Producto {
	        if (precio < 0) {
	            throw new IllegalArgumentException("El precio no puede ser negativo");
	        }
	    }
		
	}

