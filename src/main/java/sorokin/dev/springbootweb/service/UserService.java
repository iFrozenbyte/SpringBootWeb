package sorokin.dev.springbootweb.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import sorokin.dev.springbootweb.dto.request.UserRequestDto;
import sorokin.dev.springbootweb.dto.response.UserResponseDto;
import sorokin.dev.springbootweb.exception.NotFoundException;
import sorokin.dev.springbootweb.model.User;

import java.util.HashSet;
import java.util.Set;

import static sorokin.dev.springbootweb.converter.UserConverter.toDto;

@Service
public class UserService {
    private int userId = 1;
    private final Set<User> users = new HashSet<>();
    private final PetService petService;

    public UserService(@Lazy PetService petService) {
        this.petService = petService;
    }

    public UserResponseDto createUser(UserRequestDto userRequestDto) {
        User user = new User(
                userId++,
                userRequestDto.getName(),
                userRequestDto.getEmail(),
                userRequestDto.getAge(),
                new HashSet<>()
        );
        users.add(user);

        return toDto(user);
    }

    public UserResponseDto getUserById(int id) {
        User user = findUserById(id);
        return toDto(user);
    }

    public void deleteUser(int id) {
        User user = findUserById(id);
        user.getPets().clear();
        users.remove(user);
        petService.deletePetsByUserId(id);
    }

    public UserResponseDto updateUser(int id, UserRequestDto userRequestDto) {
        User user = findUserById(id);
        user.setName(userRequestDto.getName());
        user.setEmail(userRequestDto.getEmail());
        user.setAge(userRequestDto.getAge());

        return toDto(user);
    }

    public User findUserById(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst().orElseThrow(() ->
                new NotFoundException("Пользователь с id " + id + " не найден."));
    }
}