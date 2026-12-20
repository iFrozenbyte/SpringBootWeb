package sorokin.dev.springbootweb.converter;

import sorokin.dev.springbootweb.dto.response.PetResponseDto;
import sorokin.dev.springbootweb.model.Pet;

public class PetConverter {

    public static PetResponseDto toDto(Pet entity) {
        return new PetResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getUserId()
        );
    }
}
