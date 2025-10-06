package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class UsuarioCorreoDuplicadoException extends RuntimeException {
    public UsuarioCorreoDuplicadoException(String message) {
        super(message);
    }
}
