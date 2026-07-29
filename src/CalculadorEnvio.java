public class CalculadorEnvio {

    private IEstrategiaEnvio estrategiaEnvio;

    public CalculadorEnvio(IEstrategiaEnvio estrategiaEnvio) {
        this.estrategiaEnvio = estrategiaEnvio;
    }

    public double calcularCosto(Pedido pedido) {
        return estrategiaEnvio.calcularCosto(pedido);
    }
}