package Pedido;
import java.util.ArrayList;
import java.util.List;
public class Pedido {
	 private List<Integer> productos = new ArrayList<>();
	    public void agregarProducto(int precio) {
	        if (precio > 0) {
	            productos.add(precio);
	        }
	    }
	    public boolean confirmarPedido() {
	        if (productos.isEmpty()) {
	            return false;
	        }
	        return true;
	    }
	    public int getTotal() {
	        int total = 0;
	        for (Integer precio : productos) {
	            total += precio;
	        }
	        return total;
	    }
	    public boolean cancelarPedido(String estadoPedido) {

	        return estadoPedido.equals("EN_ESPERA");

	    }
}
