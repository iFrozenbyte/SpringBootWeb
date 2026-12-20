package sorokin.dev.springbootweb.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PetCreateRequestDto {

    @NotNull(message = "поле <name> не может быть null")
    @NotBlank(message = "поле <name> не может быть пустым")
    private String name;

    @Min(value = 1, message = "userId не может быть меньше 1")
    @NotNull(message = "поле <userId> не может быть null")
    private Integer userId;
}