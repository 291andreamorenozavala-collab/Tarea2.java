public class EnvioPorDron implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 3.0 + 10.0;
    }
}