public class ControladorErroresCentral {
    private final ValidadorPedido validador = new ValidadorPedido();

    public String procesarPedido(String producto, int cantidad, double precioUnitario, int stockDisponible) {
        try {
            return "[200 OK] " + validador.confirmar(producto, cantidad, precioUnitario, stockDisponible);
        } catch (StockInsuficienteException e) {
            return "[409 " + e.getCodigoError() + "] " + e.getMessage();
        } catch (DatosPedidoInvalidosException e) {
            return "[400 " + e.getCampo().toUpperCase(java.util.Locale.ROOT) + "] " + e.getMessage();
        } catch (NegocioException e) {
            return "[422 " + e.getCodigoError() + "] " + e.getMessage();
        }
    }
}
