
public class Cliente {
	private String nombre, email;
	private CarritoDeCompras carrito;
	
	public Cliente(String nombre, String email) {
		// TODO Auto-generated constructor stub
		this.nombre = nombre;
		this.email = email;
		this.carrito = new CarritoDeCompras();
	}

	public void comprar() {
		System.out.println("--- Inicio de Compra para: " + this.nombre + " ---");
		
		  // Creamos los productos
        Producto p1 = new Producto("Laptop Gamer", 1200.50);
        Producto p2 = new Producto("Teclado Mecánico", 85.99);
        Producto p3 = new Producto("Mouse Inalámbrico", 30.00);
        Producto p4 = new Producto("Monitor 4K", 450.00);
        
        // Agregamos los productos al carrito del cliente
        carrito.agregarProducto(p1);
        carrito.agregarProducto(p2);
        carrito.agregarProducto(p3);
        carrito.agregarProducto(p4);
        
        // Calculamos el total
        double totalFinal = carrito.calcularTotal();
        
        System.out.println("------------------------------------------");
        System.out.printf("Costo Total de la Compra: $%.2f%n", totalFinal);
        System.out.println("------------------------------------------");
	}

}
