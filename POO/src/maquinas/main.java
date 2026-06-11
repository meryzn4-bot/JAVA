package maquinas;

import maquinas.monedas;
import maquinas.Producto;
import maquinas.maquina_expendedora;


public class main {
	
	
	public static void main(String[] args) {
		
        // 1. Crear producto y máquina con stock por defecto (10 unidades)
		
        Producto agua = new Producto("Agua", 0.65);
        maquina_expendedora maquina = new maquina_expendedora(agua);
        System.out.println("Estado inicial de la máquina:");
        System.out.println(maquina);
        System.out.println("----------------------------------------");

        // 2. El usuario introduce una moneàda de un euro.
        
        double cambio1 = maquina.insertarDinero(monedas.UN_EURO);
        System.out.printf("Usuario introduce: %.2f€%n", cambio1);

        // 3. El usuario pide la devolución del dinero.
        
        double devuelto = maquina.devolverDinero();
        System.out.printf("Usuario solicita devolución. Recibe: %.2f€%n", devuelto);
        System.out.println("----------------------------------------");

        // 4. El usuario introduce una moneda de 10 céntimos y otra de 50 céntimos.
        // Demostración del uso de varargs pasando múltiples argumentos separados por comas
        
        double cambio2 = maquina.insertarDinero(monedas.DIEZ_CENT, monedas.CINCUENTA_CENT);
        System.out.printf("Usuario introduce monedas. Total introducido ahora: %.2f€%n", cambio2);

        // 5. Solicita a la máquina comprar el producto (Falso por saldo insuficiente: 0.60 < 0.65)
        
        boolean compra1 = maquina.comprar();
        System.out.println("¿Compra exitosa? " + compra1 + " (Esperado: false)");
        System.out.println("----------------------------------------");

        // 6. El usuario introduce 10 céntimos más.
        
        double cambio3 = maquina.insertarDinero(monedas.DIEZ_CENT);
        System.out.printf("Usuario introduce: %.2f€%n", cambio3);

        // 7. Solicita de nuevo la compra (Debe ser aceptada: 0.70 >= 0.65)
        
        boolean compra2 = maquina.comprar();
        System.out.println("¿Compra exitosa? " + compra2 + " (Esperado: true)");
        System.out.println("----------------------------------------");

        // 8. Muestra el estado final de la máquina
        
        System.out.println("Estado final de la máquina (toString):");
        System.out.println(maquina);
    }
}


