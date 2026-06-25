package Pedido;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class PedidoTest1 {
	@Test
    public void deberiaRegistrarPedidoCorrectamente() {
    Pedido pedido = new Pedido();
    
    pedido.agregarProducto(35);
    
    pedido.agregarProducto(10);
    
    boolean resultado = pedido.confirmarPedido();
    assertTrue(resultado);
    assertEquals(45, pedido.getTotal());
	}

}
