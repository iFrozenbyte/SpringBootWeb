package sorokin.dev.springbootweb;

import org.junit.jupiter.api.Test;

import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class UserControllerTest extends AbstractWebTest {

    @Test
    void createUser_returns201AndDto() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "name": "Alice",
                                  "email": "alice@example.com",
                                  "age": 30
                                }
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Alice"))
                .andExpect(jsonPath("$.email").value("alice@example.com"))
                .andExpect(jsonPath("$.age").value(30))
                .andExpect(jsonPath("$.pets").isArray())
                .andExpect(jsonPath("$.pets").isEmpty());
    }

    @Test
    void getUserById_returns200WithPets() throws Exception {
        // создаём пользователя
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Bob","email":"bob@example.com","age":25}
                                """))
                .andExpect(status().isCreated());

        // получаем по ID
        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Bob"))
                .andExpect(jsonPath("$.pets").isArray());
    }

    @Test
    void getUserById_notFound_returns404WithServerMessageError() throws Exception {
        mockMvc.perform(get("/users/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Ресурс не найден"))
                .andExpect(jsonPath("$.detailedMessage").value("Пользователь с id 999 не найден."))
                .andExpect(jsonPath("$.errorTime").exists());
    }

    @Test
    void createUser_invalidFields_returns400() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"","email":"not-an-email","age":-5}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Ошибка валидации"))
                .andExpect(jsonPath("$.detailedMessage").exists())
                .andExpect(jsonPath("$.errorTime").exists());
    }

    @Test
    void createUser_missingAge_returns400() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Alice","email":"alice@example.com"}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detailedMessage").value(org.hamcrest.Matchers.containsString("age")));
    }

    @Test
    void updateUser_preservesPets() throws Exception {
        // создаём пользователя
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Alice","email":"alice@example.com","age":30}
                                """))
                .andExpect(status().isCreated());

        // создаём питомца
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":1}
                                """))
                .andExpect(status().isCreated());

        // обновляем пользователя
        mockMvc.perform(put("/users/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Alice Updated","email":"alice2@example.com","age":31}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Alice Updated"))
                .andExpect(jsonPath("$.email").value("alice2@example.com"))
                .andExpect(jsonPath("$.pets.length()").value(1))
                .andExpect(jsonPath("$.pets[0].name").value("Rex"));
    }

    @Test
    void deleteUser_removesUserAndPets() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Alice","email":"alice@example.com","age":30}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":1}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isNotFound());

        mockMvc.perform(get("/pets/1"))
                .andExpect(status().isNotFound());
    }
}