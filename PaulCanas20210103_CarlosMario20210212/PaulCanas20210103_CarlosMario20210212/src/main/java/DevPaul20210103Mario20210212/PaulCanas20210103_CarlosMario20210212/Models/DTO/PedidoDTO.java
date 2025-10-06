package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PedidoDTO {

    // Se incluye para lecturas/updates; en creación puede ir null
    private Long idPedido;

    @PastOrPresent(message = "La fecha del pedido no puede ser futura")
    private LocalDate fechaPedido;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.00", inclusive = true, message = "El monto debe ser mayor o igual a 0.00")
    @Digits(integer = 8, fraction = 2, message = "El monto debe tener hasta 8 enteros y 2 decimales")
    private BigDecimal monto;

    @NotNull(message = "El id del cliente es obligatorio")
    private Long idCliente;
}
