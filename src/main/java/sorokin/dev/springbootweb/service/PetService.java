package sorokin.dev.springbootweb.service;

import org.springframework.stereotype.Service;
import sorokin.dev.springbootweb.dto.request.PetCreateRequestDto;
import sorokin.dev.springbootweb.dto.request.PetUpdateRequestDto;
import sorokin.dev.springbootweb.dto.response.PetResponseDto;
import sorokin.dev.springbootweb.exception.NotFoundException;
import sorokin.dev.springbootweb.model.Pet;
import sorokin.dev.springbootweb.model.User;

import java.util.HashSet;
import java.util.Set;

import static sorokin.dev.springbootweb.converter.PetConverter.toDto;

@Service
public class PetService {
    private final UserService userService;
    private int petId = 1;
    private final Set<Pet> pets = new HashSet<>();

    public PetService(UserService userService) {
        this.userService = userService;
    }

    public PetResponseDto createPet(PetCreateRequestDto petDto) {
        User user = userService.findUserById(petDto.getUserId());
        Pet pet = new Pet(
                petId++,
                petDto.getName(),
                petDto.getUserId()
        );
        user.getPets().add(pet);
        pets.add(pet);

        return toDto(pet);
    }

    public PetResponseDto getPetById(int id) {
        return toDto(findPetById(id));
    }

    public void deletePetById(int id) {
        Pet pet = findPetById(id);
        User user = userService.findUserById(pet.getUserId());
        user.getPets().remove(pet);
        pets.removeIf(p -> p.getId() == id);
    }

    public void deletePetsByUserId(int userId) {
        pets.removeIf(pet -> pet.getUserId() == userId);
    }

    public PetResponseDto updatePetById(int id, PetUpdateRequestDto updatePet) {
        Pet pet = findPetById(id);
        pet.setName(updatePet.getName());

        return toDto(pet);
    }

    private Pet findPetById(int id) {
        return pets.stream().filter(p -> p.getId() == id).findFirst().orElseThrow(
                () -> new NotFoundException("Питомец с id " + id + " не найден.")
        );
    }
}