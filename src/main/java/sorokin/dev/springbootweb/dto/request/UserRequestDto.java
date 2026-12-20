package sorokin.dev.springbootweb.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserRequestDto {
    @NotNull(message = "поле <name> не может быть null")
    @NotBlank(message = "поле <name> не может быть пустым")
    private String name;

    @Email
    @NotNull(message = "поле <email> не может быть null")
    @NotBlank(message = "поле <email> не может быть пустым")
    private String email;

    @Min(value = 0, message = "Возраст не может быть отрицательным")
    @Max(value = 150, message = "Возраст не может быть больше 150-ти лет")
    @NotNull(message = "поле <age> не может быть null")
    private Integer age;
}
