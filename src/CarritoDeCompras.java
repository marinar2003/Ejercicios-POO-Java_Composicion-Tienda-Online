
public class CarritoDeCompras {
	private Producto[] productoArray;
	private int contador;
	
	public CarritoDeCompras() {
		// TODO Auto-generated constructor stub
		productoArray = new Producto[5];
		contador = 0;
	}
	
	public int getContador() {
		return contador;
	}
	
	public void agregarProducto(Producto producto) {
		if(contador < productoArray.length) {
			productoArray[contador] = producto;
			
			contador++;
			
			System.out.println("El producto agregado: " + producto.getNombre());
		}else {
			System.out.println("Error!. El carrito esta lleno. No se pueden agregar productos.");
		}
	}
	
	public double calcularTotal() {
		double total =0.0;
		for (int x= 0; x < contador; x++) {
			total+= productoArray[x].getPrecio();
		}
		return total;
	}

}
