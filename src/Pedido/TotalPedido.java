package Pedido;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TotalPedido {

	@Test
	public void deberiaCalcularElTotalDelPedido() {

	    Pedido pedido = new Pedido();

	    pedido.agregarProducto(25);
	    pedido.agregarProducto(15);
	    pedido.agregarProducto(20);

	    assertEquals(60, pedido.getTotal());

	}

}


