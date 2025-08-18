
import com.example.microserviceclasses.controller.ClassController;
import com.example.microserviceclasses.dto.ParentClassDTO;
import com.example.microserviceclasses.entity.ClassEntity;
import com.example.microserviceclasses.service.ClassService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ContextConfiguration(classes = ClassController.class)
@WebMvcTest
public class ClassControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ClassService classService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testAddClass() throws Exception {
        ClassEntity entity = new ClassEntity();
        entity.setId(1L);
        entity.setName("Warrior");

        // mock service call
        Mockito.when(classService.save(any(ClassEntity.class))).thenReturn(entity);

        mockMvc.perform(post("/api/classes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(entity)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Warrior"));
    }

    @Test
    public void testGetById() throws Exception {
        ClassEntity entity = new ClassEntity();
        entity.setId(2L);
        entity.setName("Mage");

        Mockito.when(classService.getById(2L)).thenReturn(entity);

        mockMvc.perform(get("/api/classes/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2L))
                .andExpect(jsonPath("$.name").value("Mage"));
    }

    @Test
    public void testGetNestedClasses() throws Exception {
        ParentClassDTO parent1 = new ParentClassDTO( "Warrior");
        ParentClassDTO parent2 = new ParentClassDTO("Wizard");
        List<ParentClassDTO> parents = Arrays.asList(parent1, parent2);

        Mockito.when(classService.getNestedClasses()).thenReturn(parents);

        mockMvc.perform(get("/api/classes/nested"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Warrior"))
                .andExpect(jsonPath("$[1].name").value("Wizard"));
    }
}
