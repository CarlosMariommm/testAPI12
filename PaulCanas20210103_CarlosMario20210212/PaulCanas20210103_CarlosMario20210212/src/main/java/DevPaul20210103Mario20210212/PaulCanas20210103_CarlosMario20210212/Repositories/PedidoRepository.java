package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Repositories;

import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities.Pedido;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    Page<Pedido> findAll(Pageable pageable);
}
