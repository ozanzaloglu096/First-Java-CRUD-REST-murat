package pl.vistula.crud.error;

/** Mapped to 404 Not Found by {@link ApiExceptionHandler}. */
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}
