package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Repositories;

import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Page<Cliente> findAll(Pageable pageable);
    Optional<Cliente> findByDui(String dui);

}
