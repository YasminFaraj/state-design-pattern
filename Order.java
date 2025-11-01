public class Order {
    private IOrderState estadoAtual;

    public Order() {
        this.estadoAtual = new NewState(); // estado inicial
    }

    public IOrderState getEstadoAtual() {
        return estadoAtual;
    }

    public void setEstadoAtual(IOrderState estadoAtual) {
        this.estadoAtual = estadoAtual;
    }

    public void pagar() {
        estadoAtual.pagar(this);
    }

    public void enviar() {
        estadoAtual.enviar(this);
    }

    public void entregar() {
        estadoAtual.entregar(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }
}
