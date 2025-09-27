import java.util.Scanner;

public class MainPrueba {

	public static void main(String[] args) {
		// Creamos UNA única instancia de Scanner para todo el programa
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("==========================================");
        System.out.println("         REGISTRO DE CLIENTE");
        System.out.println("==========================================");

        // 1. Pedir datos del Cliente por consola
        System.out.print("Ingresa tu Nombre Completo: ");
        String nombreCliente = teclado.nextLine();
        
        System.out.print("Ingresa tu Email: ");
        String emailCliente = teclado.nextLine();
        
        // 2. Creamos el objeto Cliente con los datos ingresados
        Cliente comprador = new Cliente(nombreCliente, emailCliente);
        
        // 3. Iniciamos la compra, pasando el Scanner
        comprador.comprar();
        
        // IMPORTANTE: Cerramos el Scanner al finalizar en el main, que es donde se creó.
        teclado.close();
	}

}
