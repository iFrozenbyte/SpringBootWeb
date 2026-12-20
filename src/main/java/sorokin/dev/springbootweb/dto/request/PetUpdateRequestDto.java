package sorokin.dev.springbootweb.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PetUpdateRequestDto {

    @NotNull(message = "поле <name>  не может быть null")
    @NotBlank(message = "поле <name> не может быть пустым")
    private String name;
}