public class NewState implements IOrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("Pagamento realizado com sucesso.");
        order.setEstadoAtual(new PagoState());
    }

    @Override
    public void enviar(Order order) {
        System.out.println("Não é possível enviar o pedido antes do pagamento.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("Pedido ainda não foi pago nem enviado.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Pedido cancelado.");
        order.setEstadoAtual(new CanceladoState());
    }
}
