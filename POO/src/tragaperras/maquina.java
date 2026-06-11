package tragaperras;
import java.util.ArrayList;
import tragaperras.premio;
import tragaperras.fruta;
import java.util.Collections;
import java.util.Random;

public class maquina {
	
	// 1.PROPIEDADES  (attributos )
	

	
	private final int casillas ;
	private double preciojugada ;
	private double credito ; 
	private final ArrayList<premio> premios; 
	 
	
	// 2.CONSTRUCTOR 
	
	public maquina(	int casillas , double preciojugada, premio...premios ) {
		this.casillas = casillas ; 
		this.preciojugada = preciojugada;
		this.credito = 0.0;
		this.premios = new ArrayList<>();
		Collections.addAll(this.premios, premios);
		
		
		}


    //3.METODOS GETTERS Y SETTERS 
	
	public int getCasillas() {
        return casillas;
    }

    public double getPrecioJugada() {
        return preciojugada;
    }

    public void setPrecioJugada(double precioJugada) {
        this.preciojugada = precioJugada; // [cite: 60]
    }

    public double getCredito() {
        return credito;}
    
     // POPIEDAD DINAMICA : Se podrá hacer una jugada si el crédito es mayor o igual al precio de la jugada.
    
    
    public boolean isJugadaDisponible() {
        return this.credito >= this.preciojugada; 
    }
    
    //4.FUNCIONALIDAD DE LA MAQUINA 	
    
    public void incrementarcredito(double cantidad) {
    	this.credito += cantidad ;  
    	
    }
    
    private ArrayList<fruta> generarCombinacion() {
        ArrayList<fruta> combinacion = new ArrayList<>(this.casillas); 
        Random random = new Random(); 
        fruta[] todas = fruta.values();  //array con todos los valores del enum

        for (int i = 0; i < this.casillas; i++) { //generamos un número entre 0 y el número de valores del enum
            int index = random.nextInt(todas.length); 
            fruta fruta = todas[index]; //seleccionamos ese valor del enum 
            combinacion.add(fruta); 
        }
        return combinacion; 
    }
    
    
    public ArrayList<fruta> jugar() {
       
        if (!isJugadaDisponible()) {
            return null; 
        }

        this.credito -= this.preciojugada; 
        ArrayList<fruta> combinacionGenerada = generarCombinacion(); 

        
        for (premio p : this.premios) {
            if (combinacionGenerada.equals(p.getCombinacion())) { 
                this.credito += p.getCantidad(); 
                break; 
            }
        }

        return combinacionGenerada; 
    }
    
	
	
    
    
    
    
    
    
    
    
    
    
	

}
