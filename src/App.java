public class App {

    public static void main(String[] args) {

        Pedido pedido = new Pedido(10);

        CalculadorEnvio calculadorEstandar =
                new CalculadorEnvio(new EnvioEstandar());

        CalculadorEnvio calculadorExpress =
                new CalculadorEnvio(new EnvioExpress());

        CalculadorEnvio calculadorInternacional =
                new CalculadorEnvio(new EnvioInternacional());

        CalculadorEnvio calculadorDron =
                new CalculadorEnvio(new EnvioPorDron());

        System.out.println(
                "Envío estándar: " +
                calculadorEstandar.calcularCosto(pedido)
        );

        System.out.println(
                "Envío express: " +
                calculadorExpress.calcularCosto(pedido)
        );

        System.out.println(
                "Envío internacional: " +
                calculadorInternacional.calcularCosto(pedido)
        );

        System.out.println(
                "Envío por dron: " +
                calculadorDron.calcularCosto(pedido)
        );
    }
}