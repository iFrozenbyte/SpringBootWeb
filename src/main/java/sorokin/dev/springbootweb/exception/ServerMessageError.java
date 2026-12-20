package sorokin.dev.springbootweb.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ServerMessageError {
    private String message;
    private String detailedMessage;
    private LocalDateTime errorTime;
}