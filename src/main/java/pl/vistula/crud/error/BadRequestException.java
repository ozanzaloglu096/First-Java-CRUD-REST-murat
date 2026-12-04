package pl.vistula.crud.error;

/** Mapped to 400 Bad Request by {@link ApiExceptionHandler}. */
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}
