public class EntregueState implements IOrderState {

    @Override
    public void pagar(Order order) {
        System.out.println("O pedido já foi concluído.");
    }

    @Override
    public void enviar(Order order) {
        System.out.println("O pedido já foi entregue.");
    }

    @Override
    public void entregar(Order order) {
        System.out.println("O pedido já está entregue.");
    }

    @Override
    public void cancelar(Order order) {
        System.out.println("Não é possível cancelar um pedido já entregue.");
    }
}
