package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Controller;

import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Exceptions.ExceptionsNotFound;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO.ClienteDTO;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Services.ClienteServices;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
@CrossOrigin
public class ClienteController {

    @Autowired
    private ClienteServices service;

    // 🔹 Obtener todos los clientes con paginación
    @GetMapping("/getAllClientes")
    public ResponseEntity<?> getAllClientes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        if (size <= 0 || size > 50) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "El tamaño de la página debe estar entre 1 y 50"
            ));
        }

        Page<ClienteDTO> clientes = service.getAllClientese(page, size);
        if (clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "status", "No hay clientes registrados"
            ));
        }
        return ResponseEntity.ok(clientes);
    }

    // 🔹 Obtener todos los clientes sin paginación
    @GetMapping("/list")
    public ResponseEntity<List<ClienteDTO>> getListClientes() {
        return ResponseEntity.ok(service.getAllClientese());
    }

    // 🔹 Buscar cliente por DUI
    @GetMapping("/dui/{dui}")
    public ResponseEntity<ClienteDTO> getClienteByDui(@PathVariable String dui) {
        return ResponseEntity.ok(service.findByDui(dui));
    }

    // 🔹 Insertar nuevo cliente
    @PostMapping("/newCliente")
    public ResponseEntity<Map<String, Object>> insertCliente(@Valid @RequestBody ClienteDTO json) {
        try {
            ClienteDTO response = service.insert(json);
            if (response == null) {
                return ResponseEntity.badRequest().body(Map.of(
                        "error", "Inserción incorrecta",
                        "estatus", "Inserción incorrecta",
                        "descripcion", "Verifique los valores"
                ));
            }
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "estado", "Completado",
                    "data", response
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error al registrar Cliente",
                    "detail", e.getMessage()
            ));
        }
    }

    // 🔹 Actualizar cliente
    @PutMapping("/updateCliente/{id}")
    public ResponseEntity<?> updateCliente(
            @PathVariable Long id,
            @Valid @RequestBody ClienteDTO clienteDTO,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }

        try {
            ClienteDTO clienteActualizado = service.update(id, clienteDTO);
            return ResponseEntity.ok(clienteActualizado);
        } catch (ExceptionsNotFound e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "error", e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "error", "Error inesperado",
                    "detail", e.getMessage()
            ));
        }
    }

    // 🔹 Eliminar cliente
    @DeleteMapping("/deleteCliente/{id}")
    public ResponseEntity<Map<String, Object>> deleteCliente(@PathVariable Long id) {
        try {
            if (!service.delete(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("X-Mensaje-Error", "Cliente no encontrado")
                        .body(Map.of(
                                "error", "Not found",
                                "mensaje", "El cliente no ha sido encontrado",
                                "timestamp", Instant.now().toString()
                        ));
            }

            return ResponseEntity.ok(Map.of(
                    "status", "Proceso completado",
                    "message", "Cliente eliminado exitosamente"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",
                    "message", "Error al eliminar el cliente",
                    "detail", e.getMessage()
            ));
        }
    }
}
