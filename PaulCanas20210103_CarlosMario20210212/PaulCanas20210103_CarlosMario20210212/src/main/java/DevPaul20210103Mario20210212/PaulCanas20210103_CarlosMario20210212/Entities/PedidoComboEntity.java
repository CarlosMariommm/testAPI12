package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "VW_PEDIDO_COMBO")
public class PedidoComboEntity {

    @Id
    @Column(name = "IDPEDIDO")
    private Long idPedido;

    @Column(name = "NOMBRECLIENTE")
    private String nombreCliente;
}
