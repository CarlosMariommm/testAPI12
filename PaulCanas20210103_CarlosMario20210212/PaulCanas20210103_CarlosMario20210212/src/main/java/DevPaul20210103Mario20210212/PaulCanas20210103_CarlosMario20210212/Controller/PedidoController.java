package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Controller;

import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Exceptions.ExceptionsNotFound;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO.PedidoComboDTO;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO.PedidoDTO;
import DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Services.PedidoServices;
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
@RequestMapping("/api/pedidos")
@CrossOrigin
public class PedidoController {

    @Autowired
    private PedidoServices service;

    // 🔹 Obtener todos los pedidos con paginación
    @GetMapping("/getAllPedidos")
    public ResponseEntity<?> getAllPedidos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ){
        if (size <= 0 || size > 50) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "El tamaño de la página debe estar entre 1 y 50"
            ));
        }

        Page<PedidoDTO> pedidos = service.getAllPedidos(page, size);
        if (pedidos.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                    "status", "No hay pedidos registrados"
            ));
        }
        return ResponseEntity.ok(pedidos);
    }

    // 🔹 Obtener todos los pedidos sin paginación
    @GetMapping("/list")
    public ResponseEntity<List<PedidoDTO>> getListPedidos() {
        return ResponseEntity.ok(service.getAllPedidos());
    }

    // 🔹 Obtener pedidos para combo
    @GetMapping("/combo")
    public ResponseEntity<List<PedidoComboDTO>> getPedidosForCombo() {
        return ResponseEntity.ok(service.getPedidosForCombo());
    }

    // 🔹 Buscar pedido por id
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> getPedidoById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    // 🔹 Insertar nuevo pedido
    @PostMapping("/newPedido")
    public ResponseEntity<Map<String, Object>> insertPedido(@Valid @RequestBody PedidoDTO json) {
        try {
            PedidoDTO response = service.insert(json);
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
                    "message", "Error al registrar Pedido",
                    "detail", e.getMessage()
            ));
        }
    }

    // 🔹 Actualizar pedido
    @PutMapping("/updatePedido/{id}")
    public ResponseEntity<?> updatePedido(
            @PathVariable Long id,
            @Valid @RequestBody PedidoDTO pedidoDTO,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            Map<String, String> errores = new HashMap<>();
            bindingResult.getFieldErrors().forEach(error ->
                    errores.put(error.getField(), error.getDefaultMessage()));
            return ResponseEntity.badRequest().body(errores);
        }

        try {
            PedidoDTO pedidoActualizado = service.update(id, pedidoDTO);
            return ResponseEntity.ok(pedidoActualizado);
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

    // 🔹 Eliminar pedido
    @DeleteMapping("/deletePedido/{id}")
    public ResponseEntity<Map<String, Object>> deletePedido(@PathVariable Long id) {
        try {
            if (!service.delete(id)) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .header("X-Mensaje-Error", "Pedido no encontrado")
                        .body(Map.of(
                                "error", "Not found",
                                "mensaje", "El pedido no ha sido encontrado",
                                "timestamp", Instant.now().toString()
                        ));
            }

            return ResponseEntity.ok(Map.of(
                    "status", "Proceso completado",
                    "message", "Pedido eliminado exitosamente"
            ));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "Error",
                    "message", "Error al eliminar el pedido",
                    "detail", e.getMessage()
            ));
        }
    }
}

