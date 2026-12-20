package sorokin.dev.springbootweb;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import sorokin.dev.springbootweb.service.PetService;
import sorokin.dev.springbootweb.service.UserService;

@SpringBootTest
@AutoConfigureMockMvc
public class AbstractWebTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected UserService userService;

    @Autowired
    protected PetService petService;

    @BeforeEach
    void resetState() throws Exception {
        var usersField = UserService.class.getDeclaredField("users");
        usersField.setAccessible(true);
        ((java.util.Set<?>) usersField.get(userService)).clear();

        var userIdField = UserService.class.getDeclaredField("userId");
        userIdField.setAccessible(true);
        userIdField.setInt(userService, 1);

        var petsField = PetService.class.getDeclaredField("pets");
        petsField.setAccessible(true);
        ((java.util.Set<?>) petsField.get(petService)).clear();

        var petIdField = PetService.class.getDeclaredField("petId");
        petIdField.setAccessible(true);
        petIdField.setInt(petService, 1);
    }
}