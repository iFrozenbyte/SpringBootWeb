package sorokin.dev.springbootweb.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class PetResponseDto {
    private int      id;
    private String   name;
    private int      userId;
}