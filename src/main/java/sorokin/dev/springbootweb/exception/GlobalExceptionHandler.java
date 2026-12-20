package sorokin.dev.springbootweb.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 400 — ошибки валидации @Valid
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ServerMessageError> handleValidation(MethodArgumentNotValidException ex) {
        String details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining("; "));

        ServerMessageError body = new ServerMessageError(
                "Ошибка валидации",
                details,
                LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 400 — неверный тип в path/query (например, /users/abc)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ServerMessageError> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        ServerMessageError body = new ServerMessageError(
                "Неверный формат параметра",
                "Параметр '" + ex.getName() + "' имеет неверный тип: " + ex.getValue(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
    }

    // 404 — объект не найден
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ServerMessageError> handleNotFound(NotFoundException ex) {
        ServerMessageError body = new ServerMessageError(
                "Ресурс не найден",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ServerMessageError> handleNotReadable(HttpMessageNotReadableException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ServerMessageError(
                "Неверный формат запроса",
                "Тело запроса не может быть прочитано",
                LocalDateTime.now()
        ));
    }

    // 500 — всё остальное (неожиданные ошибки)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ServerMessageError> handleUnexpected(Exception ex) {
        ServerMessageError body = new ServerMessageError(
                "Внутренняя ошибка сервера",
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}