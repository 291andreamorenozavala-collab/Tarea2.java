public class EnvioInternacional implements IEstrategiaEnvio {

    @Override
    public double calcularCosto(Pedido pedido) {
        return pedido.getPeso() * 5.0 + 20.0;
    }
}