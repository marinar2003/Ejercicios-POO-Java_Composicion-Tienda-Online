import java.util.Scanner;

public class Cliente {
	private String nombre, email;
	private CarritoDeCompras carrito;
	private Scanner teclado;
	
	public Cliente(String nombre, String email) {
		// TODO Auto-generated constructor stub
		this.nombre = nombre;
		this.email = email;
		this.carrito = new CarritoDeCompras();
		this.teclado = new Scanner(System.in);
	}

	public void comprar() {
		System.out.println("--- Inicio de Compra para: " + this.nombre + " ---");
		System.out.println("Instrucción: Ingresa el nombre y el precio de los productos (máximo 5).");
        
        String respuesta = "S";
        
        while (respuesta.equalsIgnoreCase("S") && carrito.getContador() < 5) {
            System.out.println("\n--- Ingreso de Producto " + (carrito.getContador() + 1) + " ---");

            // Pedir Nombre
            System.out.print("Nombre del Producto: ");
            String nombre = teclado.nextLine();
            
            // Pedir Precio
            double precio = 0.0;
            boolean precioValido = false;
            while (!precioValido) {
                try {
                    System.out.print("Precio (Ej: 15.99): ");
                    precio = Double.parseDouble(teclado.nextLine());
                    precioValido = true;
                } catch (NumberFormatException e) {
                    System.out.println("¡Error! Por favor, ingresa un número válido para el precio.");
                }
            }
		
         // Creamos y agregamos el producto
            Producto nuevoProducto = new Producto(nombre, precio);
            carrito.agregarProducto(nuevoProducto);
            
            // Preguntar si quiere agregar otro
            if (carrito.getContador() < 5) {
                System.out.print("\n¿Deseas agregar otro producto? (S/N): ");
                respuesta = teclado.nextLine();
            } else {
                System.out.println("\n¡El carrito ha alcanzado su capacidad máxima (5 productos)!");
            }
        }
        
        // Calculamos el total
        double totalFinal = carrito.calcularTotal();
        
        System.out.println("------------------------------------------");
        System.out.printf("Costo Total de la Compra: $%.2f%n", totalFinal);
        System.out.println("------------------------------------------");
        
        teclado.close();
	}

}
