import java.util.Locale;

public class ValidadorPedido {
    public String confirmar(String producto, int cantidad, double precioUnitario, int stockDisponible)
            throws NegocioException {
        if (producto == null || producto.isBlank()) {
            throw new DatosPedidoInvalidosException("producto", "El nombre del producto es obligatorio.");
        }
        if (cantidad <= 0) {
            throw new DatosPedidoInvalidosException("cantidad", "La cantidad debe ser mayor que cero.");
        }
        if (precioUnitario <= 0) {
            throw new DatosPedidoInvalidosException("precioUnitario", "El precio unitario debe ser mayor que cero.");
        }
        if (cantidad > stockDisponible) {
            throw new StockInsuficienteException(producto, stockDisponible, cantidad);
        }
        double total = cantidad * precioUnitario;
        return String.format(Locale.US, "Pedido confirmado: %s x%d (total: %.2f)", producto, cantidad, total);
    }
}
