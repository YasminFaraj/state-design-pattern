public class Main {
    public static void main(String[] args) {
        Order pedido = new Order();

        pedido.pagar();     // muda para Pago
        pedido.enviar();    // muda para Enviado
        pedido.entregar();  // muda para Entregue
        pedido.cancelar();  // deve falhar
    }
}
