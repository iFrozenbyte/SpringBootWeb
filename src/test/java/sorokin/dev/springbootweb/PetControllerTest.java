package sorokin.dev.springbootweb;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class PetControllerTest extends AbstractWebTest {

    @BeforeEach
    void createOwner() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Alice","email":"alice@example.com","age":30}
                                """))
                .andExpect(status().isCreated());
    }

    @Test
    void createPet_returns201AndDto() throws Exception {
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":1}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Rex"))
                .andExpect(jsonPath("$.userId").value(1));
    }

    @Test
    void createPet_appearsInOwnerPets() throws Exception {
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":1}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pets.length()").value(1))
                .andExpect(jsonPath("$.pets[0].id").value(1))
                .andExpect(jsonPath("$.pets[0].name").value("Rex"))
                .andExpect(jsonPath("$.pets[0].userId").value(1));
    }

    @Test
    void deletePet_removesFromOwnerPets() throws Exception {
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":1}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(delete("/pets/1"))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pets").isEmpty());

        mockMvc.perform(get("/pets/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updatePet_renamesAndPreservesOwner() throws Exception {
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":1}
                                """))
                .andExpect(status().isCreated());

        mockMvc.perform(put("/pets/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex Updated"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Rex Updated"))
                .andExpect(jsonPath("$.userId").value(1));

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.pets[0].name").value("Rex Updated"));
    }

    @Test
    void createPet_nonExistentOwner_returns404() throws Exception {
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"Rex","userId":999}
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Ресурс не найден"))
                .andExpect(jsonPath("$.detailedMessage").value("Пользователь с id 999 не найден."))
                .andExpect(jsonPath("$.errorTime").exists());
    }

    @Test
    void createPet_invalidFields_returns400() throws Exception {
        mockMvc.perform(post("/pets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"","userId":0}
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Ошибка валидации"))
                .andExpect(jsonPath("$.detailedMessage").exists());
    }

    @Test
    void getPetById_notFound_returns404() throws Exception {
        mockMvc.perform(get("/pets/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Ресурс не найден"))
                .andExpect(jsonPath("$.detailedMessage").value("Питомец с id 999 не найден."));
    }

    @Test
    void updatePet_notFound_returns404() throws Exception {
        mockMvc.perform(put("/pets/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"X"}
                                """))
                .andExpect(status().isNotFound());
    }

    @Test
    void deletePet_notFound_returns404() throws Exception {
        mockMvc.perform(delete("/pets/999"))
                .andExpect(status().isNotFound());
    }
}