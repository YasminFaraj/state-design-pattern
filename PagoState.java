public class PagoState implements IOrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("O pedido já foi pago.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Pedido enviado com sucesso.");
        order.setEstadoAtual(new EnviadoState());
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Não é possível entregar um pedido que ainda não foi enviado.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado e pagamento estornado.");
        order.setEstadoAtual(new CanceladoState());
    }
}
