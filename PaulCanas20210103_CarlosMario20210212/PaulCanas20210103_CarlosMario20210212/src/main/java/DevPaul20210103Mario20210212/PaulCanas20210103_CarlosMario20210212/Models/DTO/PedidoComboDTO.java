package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PedidoComboDTO {
    private Long idPedido;
    private String nombreCliente; // para mostrar el cliente al que pertenece
}
