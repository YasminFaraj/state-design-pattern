public class EnviadoState implements IOrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("O pedido já foi pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("O pedido já foi enviado.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Entrega confirmada.");
        order.setEstadoAtual(new EntregueState());
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Não é possível cancelar um pedido que já foi enviado.");
    }
}
