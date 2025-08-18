//package com.example.microserviceclasses;
//
//import com.example.microserviceclasses.entity.ClassEntity;
//import com.example.microserviceclasses.repository.ClassRepository;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@DataJpaTest  // spins up only JPA layer with H2 in-memory DB
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//public class ClassRepositoryTest {
//
//    @Autowired
//    private ClassRepository classRepository;
//
//    @Test
//    public void testSaveAndFindById() {
//        // Given
//        ClassEntity entity = new ClassEntity();
//        entity.setName("Warrior");
//        entity.setParentId(0L);
//        entity.setColor("red");
//
//        // When
//        ClassEntity saved = classRepository.save(entity);
//
//        // Then
//        Optional<ClassEntity> found = classRepository.findById(saved.getId());
//        assertThat(found).isPresent();
//        assertThat(found.get().getName()).isEqualTo("Warrior");
//        assertThat(found.get().getParentId()).isEqualTo(0L);
//    }
//
//    @Test
//    public void testFindAll() {
//        // Given
//        ClassEntity e1 = new ClassEntity();
//        e1.setName("Wizard");
//        e1.setParentId(0L);
//        e1.setColor("red");
//
//        ClassEntity e2 = new ClassEntity();
//        e2.setName("Mage");
//        e2.setParentId(1L);
//        e2.setColor("red");
//
//        classRepository.save(e1);
//        classRepository.save(e2);
//
//        // When
//        List<ClassEntity> entities = classRepository.findAll();
//
//        // Then
//        assertThat(entities).hasSize(2);
//        assertThat(entities).extracting(ClassEntity::getName).contains("Wizard", "Mage");
//    }
//
//    @Test
//    public void testDelete() {
//        // Given
//        ClassEntity entity = new ClassEntity();
//        entity.setName("Rogue");
//        entity.setParentId(0L);
//        entity.setColor("red");
//        ClassEntity saved = classRepository.save(entity);
//
//        // When
//        classRepository.delete(saved);
//
//        // Then
//        Optional<ClassEntity> deleted = classRepository.findById(saved.getId());
//        assertThat(deleted).isNotPresent();
//    }
//}
