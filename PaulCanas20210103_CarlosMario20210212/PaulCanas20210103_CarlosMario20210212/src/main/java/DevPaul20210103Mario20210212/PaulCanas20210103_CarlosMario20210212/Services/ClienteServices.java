package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Services;


import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Entities.Cliente;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Exceptions.ExceptionsNotFound;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO.ClienteDTO;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Repositories.ClienteRepository;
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
public class ClienteServices {

    @Autowired
    private ClienteRepository repo;

    private ClienteDTO convertirADTO(Cliente objEntity) {
        ClienteDTO dto = new ClienteDTO();
        dto.setIdCliente(objEntity.getIdCliente());
        dto.setDui(objEntity.getDui());
        dto.setNombre(objEntity.getNombre());
        dto.setTelefono(objEntity.getTelefono());
        dto.setFechaNac(objEntity.getFechaNac());
        return dto;
    }

    private Cliente convertirAEntity(@Valid ClienteDTO json) {
        Cliente objEntity = new Cliente();
        objEntity.setIdCliente(json.getIdCliente());
        objEntity.setDui(json.getDui());
        objEntity.setNombre(json.getNombre());
        objEntity.setTelefono(json.getTelefono());
        objEntity.setFechaNac(json.getFechaNac());
        return objEntity;
    }

    public List<ClienteDTO> getAllClientese(){
        List<Cliente> pageEntity = repo.findAll();
        return pageEntity.stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public Page<ClienteDTO> getAllClientese(int page, int size) {
        Pageable pageable = PageRequest.of(page, size); //linea 1
        Page<Cliente> pageEntity = repo.findAll(pageable); // linea 2
        return pageEntity.map(this::convertirADTO);
    }

    public ClienteDTO insert(@Valid ClienteDTO jsonData) {
        if (jsonData == null){
            throw new IllegalArgumentException("La categoria no puede ser nula");
        }
        try {
            Cliente categoryEntity = convertirAEntity(jsonData);
            Cliente categorySave = repo.save(categoryEntity);
            return convertirADTO(categorySave);
        }catch (Exception e){
            log.error("Error al registrar categoría: " + e.getMessage());
            throw new ExceptionsNotFound("Error al registrar la categoría: " + e.getMessage());
        }
    }

    public ClienteDTO update(Long id, @Valid ClienteDTO jsonDTO) {
        if (jsonDTO == null){
            throw new IllegalArgumentException("La categoria no puede ser nula");
        }
        //1. Verificar la existencia del usuario
        Cliente categoryData = repo.findById(id).orElseThrow(()-> new ExceptionsNotFound("Categoría no encontrada"));
        //2. Actualizar campos
        categoryData.setDui(jsonDTO.getDui());
        categoryData.setTelefono(jsonDTO.getTelefono());
        categoryData.setNombre(jsonDTO.getNombre());
        categoryData.setFechaNac(jsonDTO.getFechaNac());
        //3. Actualizar registro
        Cliente categoryUpdate = repo.save(categoryData);
        //4. Retonar y convertir a DTO
        return convertirADTO(categoryUpdate);
    }

    public boolean delete(Long id) {
        try{
            //1. Verificar existencia de la categoría
            Cliente objEntity = repo.findById(id).orElse(null);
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

    public ClienteDTO findByDui(String dui) {
        Cliente cliente = repo.findByDui(dui)
                .orElseThrow(() -> new ExceptionsNotFound("Cliente no encontrado con DUI: " + dui));
        return convertirADTO(cliente);
    }


}
