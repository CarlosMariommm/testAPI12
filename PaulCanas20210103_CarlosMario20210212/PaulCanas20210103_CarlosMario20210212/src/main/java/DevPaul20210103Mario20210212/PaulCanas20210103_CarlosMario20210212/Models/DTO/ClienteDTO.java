package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Models.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.EqualsAndHashCode;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ClienteDTO {

    private Long idCliente;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    private String nombre;

    @NotBlank(message = "El DUI es obligatorio")
    @Pattern(regexp = "\\d{8}-\\d", message = "El DUI debe tener el formato 12345678-9")
    private String dui;

    @Pattern(regexp = "\\d{4}-\\d{4}", message = "El teléfono debe tener el formato 7777-8888")
    private String telefono;

    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    private LocalDate fechaNac;
}
