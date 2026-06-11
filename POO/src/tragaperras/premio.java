
package tragaperras;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Collections; 
import tragaperras.fruta;

public class premio {
	
	private final int cantidad;
	private final ArrayList<fruta> combinacion ;
	
	/**
     * Constructor de la clase Premio.
     * @param cantidad El dinero que se concede por este premio.
     * @param frutas Argumento de tamaño variable con las frutas de la combinación.
     */
	
	public premio(int cantidad, fruta... frutas) {
        this.cantidad = cantidad;
     // 1. Inicializamos el ArrayList vacío
        this.combinacion = new ArrayList<>(); 
        
        // 2. Usamos el método de la nota para añadir todos los elementos del varargs
        Collections.addAll(this.combinacion, frutas);
    }

	public int getCantidad() {
		return cantidad;
	}

	public ArrayList<fruta> getCombinacion() {
		return combinacion;
	}
	
	
	@Override 
	public String toString() {
        return "Premio{" +
                "cantidad=" + cantidad +
                "€, combinacion=" + combinacion +
                '}';
    }


	
	
	}
	
	
	

