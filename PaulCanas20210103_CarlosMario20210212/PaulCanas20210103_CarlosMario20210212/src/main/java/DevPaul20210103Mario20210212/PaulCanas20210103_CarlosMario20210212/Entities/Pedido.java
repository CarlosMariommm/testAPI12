package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@EqualsAndHashCode
@Table(name = "PEDIDO")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PEDIDO")
    @SequenceGenerator(name = "SEQ_PEDIDO", sequenceName = "SEQ_PEDIDO", allocationSize = 1)
    @Column(name = "IDPEDIDO")
    private Long idPedido;

    @Column(name = "FECHAPEDIDO")
    private LocalDate fechaPedido;

    @Column(name = "MONTO", precision = 10, scale = 2)
    private BigDecimal monto;

    // Relación ManyToOne con Cliente
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDCLIENTE", nullable = false)
    private Cliente cliente;
}
