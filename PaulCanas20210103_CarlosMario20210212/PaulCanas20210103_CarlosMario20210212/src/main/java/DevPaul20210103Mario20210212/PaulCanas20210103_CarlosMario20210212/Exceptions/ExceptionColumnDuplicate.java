package DevPaul20210103Mario20210212.PaulCanas20210103_CarlosMario20210212.Exceptions;

import lombok.Getter;

public class ExceptionColumnDuplicate extends RuntimeException {
    @Getter
    private String columnDuplicate;
    public ExceptionColumnDuplicate(String message) {
        super(message);
    }

    public ExceptionColumnDuplicate(String message, String columnDuplicate) {
        super(message);
        this.columnDuplicate = columnDuplicate;
    }
}
