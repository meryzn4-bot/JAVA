package tragaperras;
import java.util.Scanner;
import java.util.ArrayList;

public class programa {
	
		 public static void main(String[] args) {
		// 1. Declara y construye dos premios
		 premio premio1 = new premio(20,
		fruta.FRESA, fruta.FRESA, fruta.FRESA);
		premio premio2 = new premio(10,
		 fruta.SANDIA, fruta.FRESA, fruta.SANDIA);
		/* 2. Crea una máquina con un tamaño de combinación de 3 frutas,
		* un precio por partida de 0,5 euros
		* y los dos premios declarados previamente
		*/
		maquina maquina = new maquina(3, 0.5, premio1, premio2);
		/* 3. Solicita al usuario que introduzca por teclado la cantidad
		* de crédito para jugar.
		*/
		System.out.println("Introduzca el crédito: ");
		Scanner teclado = new Scanner(System.in);
		double credito = teclado.nextDouble();
		teclado.nextLine();
		maquina.incrementarcredito(credito);
		// 4. Jugamos mientras haya crédito disponible
		while (maquina.isJugadaDisponible()){
		//4.1 Realiza la jugada
			ArrayList<fruta> combinacion = maquina.jugar();
			//4.2 Muestra la combinación obtenida y el crédito
			System.out.println(combinacion.toString()
			+ " --- " + maquina.getCredito());
		//4.3 Pide al usuario que pulse intro para continuar
		System.out.println("Pulse Intro para volver a jugar");
		teclado.nextLine();
		}
		teclado.close();
		 }
		}


