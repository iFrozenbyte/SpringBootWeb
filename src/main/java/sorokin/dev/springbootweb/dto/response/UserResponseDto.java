package sorokin.dev.springbootweb.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
public class UserResponseDto {
    private int id;
    private String name;
    private String email;
    private int age;
    private Set<PetResponseDto> pets;
}