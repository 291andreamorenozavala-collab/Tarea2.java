public class EnvioEstandar implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 1.5;
    }
}