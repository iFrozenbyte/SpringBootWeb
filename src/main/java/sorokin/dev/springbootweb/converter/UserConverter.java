package sorokin.dev.springbootweb.converter;

import sorokin.dev.springbootweb.dto.response.PetResponseDto;
import sorokin.dev.springbootweb.dto.response.UserResponseDto;
import sorokin.dev.springbootweb.model.User;

import java.util.Set;
import java.util.stream.Collectors;

public class UserConverter {

    public static UserResponseDto toDto(User user) {
        Set<PetResponseDto> petDtos = user.getPets().stream()
                .map(PetConverter::toDto)
                .collect(Collectors.toSet());

        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                petDtos
        );
    }
}