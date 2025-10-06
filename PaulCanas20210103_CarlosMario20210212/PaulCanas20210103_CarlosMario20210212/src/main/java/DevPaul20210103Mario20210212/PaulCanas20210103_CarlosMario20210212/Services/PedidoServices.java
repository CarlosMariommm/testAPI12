package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Services;

import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities.Cliente;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities.Pedido;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities.PedidoComboEntity;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Exceptions.ExceptionsNotFound;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO.PedidoComboDTO;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO.PedidoDTO;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Repositories.ClienteRepository;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Repositories.PedidoComboRepository;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Repositories.PedidoRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@CrossOrigin
public class PedidoServices {

    @Autowired
    private PedidoRepository repo;
    @Autowired
    private ClienteRepository repoC;
    @Autowired
    private PedidoComboRepository repoCMB;

    private PedidoDTO convertirADTO(Pedido objEntity) {
        PedidoDTO dto = new PedidoDTO();
        dto.setIdCliente(objEntity.getCliente().getIdCliente());
        dto.setIdPedido(objEntity.getIdPedido());
        dto.setFechaPedido(objEntity.getFechaPedido());
        dto.setMonto(objEntity.getMonto());
        return dto;
    }

    private Pedido convertirAEntity(@Valid PedidoDTO json) {
        Pedido objEntity = new Pedido();
        Cliente cliente = repoC.findById(json.getIdCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        objEntity.setCliente(cliente);
        objEntity.setIdPedido(json.getIdPedido());
        objEntity.setFechaPedido(json.getFechaPedido());
        objEntity.setMonto(json.getMonto());
        return objEntity;
    }

    public List<PedidoDTO> getAllPedidos(){
        List<Pedido> pageEntity = repo.findAll();
        return pageEntity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public Page<PedidoDTO> getAllPedidos(int page, int size) {
        Pageable pageable = PageRequest.of(page, size); //linea 1
        Page<Pedido> pageEntity = repo.findAll(pageable); // linea 2
        return pageEntity.map(this::convertirADTO);
    }

    public List<PedidoComboDTO> getPedidosForCombo() {
        List<PedidoComboEntity> pedidos = repoCMB.findAll();
        return pedidos.stream()
                .map(p -> {
                    PedidoComboDTO dto = new PedidoComboDTO();
                    dto.setIdPedido(p.getIdPedido());
                    dto.setNombreCliente(p.getNombreCliente());
                    return dto;
                })
                .collect(Collectors.toList());
    }


    public PedidoDTO insert(@Valid PedidoDTO jsonData) {
        if (jsonData == null){
            throw new IllegalArgumentException("La categoria no puede ser nula");
        }
        try {
            Pedido categoryEntity = convertirAEntity(jsonData);
            Pedido categorySave = repo.save(categoryEntity);
            return convertirADTO(categorySave);
        }catch (Exception e){
            log.error("Error al registrar categoría: " + e.getMessage());
            throw new ExceptionsNotFound("Error al registrar la categoría: " + e.getMessage());
        }
    }

    public PedidoDTO update(Long id, @Valid PedidoDTO jsonDTO) {
        if (jsonDTO == null){
            throw new IllegalArgumentException("El pedido no puede ser nulo");
        }

        // 1. Verificar que el pedido exista
        Pedido pedidoData = repo.findById(id)
                .orElseThrow(() -> new ExceptionsNotFound("Pedido no encontrado"));

        // 2. Buscar y asignar cliente
        Cliente cliente = repoC.findById(jsonDTO.getIdCliente())
                .orElseThrow(() -> new ExceptionsNotFound("Cliente no encontrado"));
        pedidoData.setCliente(cliente);

        // 3. Actualizar solo los campos que SÍ se pueden cambiar
        pedidoData.setFechaPedido(jsonDTO.getFechaPedido());
        pedidoData.setMonto(jsonDTO.getMonto());

        // 4. Guardar
        Pedido pedidoUpdate = repo.save(pedidoData);

        // 5. Retornar DTO
        return convertirADTO(pedidoUpdate);
    }

    public boolean delete(Long id) {
        try{
            //1. Verificar existencia de la categoría
            Pedido objEntity = repo.findById(id).orElse(null);
            //2. Si el objeto existe se procede a eliminar
            if (objEntity != null){
                repo.deleteById(id);
                return true;
            }
            return false;
        }catch (EmptyResultDataAccessException e){
            throw new EmptyResultDataAccessException("No se encontró categoría con ID: "+id,1);
        }
    }

    public PedidoDTO findById(Long idPedido) {
        Pedido pedido = repo.findById(idPedido)
                .orElseThrow(() -> new ExceptionsNotFound("Pedido no encontrado"));

        return convertirADTO(pedido);
    }

}
