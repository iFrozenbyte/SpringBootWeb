package sorokin.dev.springbootweb.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sorokin.dev.springbootweb.dto.request.PetCreateRequestDto;
import sorokin.dev.springbootweb.dto.request.PetUpdateRequestDto;
import sorokin.dev.springbootweb.dto.response.PetResponseDto;
import sorokin.dev.springbootweb.service.PetService;

@RequiredArgsConstructor
@RestController
public class PetController {
    private final PetService petService;

    @PostMapping("/pets")
    public ResponseEntity<PetResponseDto> createPet(@Valid @RequestBody PetCreateRequestDto pet) {
        return ResponseEntity.status(HttpStatus.CREATED).body(petService.createPet(pet));
    }

    @GetMapping("/pets/{id}")
    public ResponseEntity<PetResponseDto> getPetById(@PathVariable int id) {
        return ResponseEntity.ok().body(petService.getPetById(id));
    }

    @DeleteMapping("/pets/{id}")
    public ResponseEntity<Void> deletePetById(@PathVariable int id) {
        petService.deletePetById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/pets/{id}")
    public ResponseEntity<PetResponseDto> updatePetById(
            @PathVariable int id,
            @Valid @RequestBody PetUpdateRequestDto pet) {
        return ResponseEntity.ok().body(petService.updatePetById(id, pet));
    }
}