package Pedido;

public class PedidoVacio {
	public static void main(String[] args) {

        Pedido pedido = new Pedido();

        boolean resultado = pedido.confirmarPedido();

        System.out.println(resultado);
    }
}
