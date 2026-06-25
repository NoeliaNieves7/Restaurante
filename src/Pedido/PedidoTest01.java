package Pedido;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PedidoTest01 {

	 @Test
	    void deberiaPermitirCancelarPedidoEnEspera() {

	        Pedido pedido = new Pedido();

	        assertTrue(pedido.cancelarPedido("EN_ESPERA"));

	    }

	    @Test
	    void noDeberiaPermitirCancelarPedidoEnPreparacion() {

	        Pedido pedido = new Pedido();

	        assertFalse(pedido.cancelarPedido("EN_PREPARACION"));

	    }

}



