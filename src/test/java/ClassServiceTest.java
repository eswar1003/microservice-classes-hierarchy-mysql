
import com.example.microserviceclasses.dto.ParentClassDTO;
import com.example.microserviceclasses.entity.ClassEntity;
import com.example.microserviceclasses.repository.ClassRepository;
import com.example.microserviceclasses.service.ClassService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ClassServiceTest {

    @Mock
    private ClassRepository classRepository;

    @InjectMocks
    private ClassService classService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testGetNestedClasses_withParentsAndChildren() {
        // given
        ClassEntity warrior = new ClassEntity();
        warrior.setId(1L);
        warrior.setParentId(0L);
        warrior.setName("Warrior");

        ClassEntity mage = new ClassEntity();
        mage.setId(2L);
        mage.setParentId(0L);
        mage.setName("Mage");

        ClassEntity fighter = new ClassEntity();
        fighter.setId(3L);
        fighter.setParentId(1L);
        fighter.setName("Fighter");

        List<ClassEntity> entities = Arrays.asList(warrior, mage, fighter);

        when(classRepository.findAll()).thenReturn(entities);

        // when
        List<ParentClassDTO> result = classService.getNestedClasses();

        // then
        assertEquals(2, result.size());

        ParentClassDTO warriorDTO = result.stream()
                .filter(p -> "Warrior".equals(p.getName()))
                .findFirst()
                .orElse(null);

        assertNotNull(warriorDTO);
        assertEquals(1, warriorDTO.getSubClasses().size());
        assertEquals("Fighter", warriorDTO.getSubClasses().get(0).getName());

        ParentClassDTO mageDTO = result.stream()
                .filter(p -> "Mage".equals(p.getName()))
                .findFirst()
                .orElse(null);

        assertNotNull(mageDTO);
        assertTrue(mageDTO.getSubClasses().isEmpty());
    }

    @Test
    public void testGetNestedClasses_withNoEntities() {
        when(classRepository.findAll()).thenReturn(Collections.emptyList());

        List<ParentClassDTO> result = classService.getNestedClasses();

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testGetById_found() {
        ClassEntity entity = new ClassEntity();
        entity.setId(10L);
        entity.setName("Priest");

        when(classRepository.findById(10L)).thenReturn(Optional.of(entity));

        ClassEntity result = classService.getById(10L);

        assertNotNull(result);
        assertEquals("Priest", result.getName());
    }

    @Test
    public void testGetById_notFound() {
        when(classRepository.findById(99L)).thenReturn(Optional.empty());

        ClassEntity result = classService.getById(99L);

        assertNull(result);
    }

    @Test
    public void testSave() {
        ClassEntity entity = new ClassEntity();
        entity.setId(5L);
        entity.setName("Rogue");

        when(classRepository.save(entity)).thenReturn(entity);

        ClassEntity result = classService.save(entity);

        assertNotNull(result);
        assertEquals("Rogue", result.getName());
        verify(classRepository, times(1)).save(entity);
    }
}
