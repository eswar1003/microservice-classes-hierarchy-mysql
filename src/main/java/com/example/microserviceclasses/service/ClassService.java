package com.example.microserviceclasses.service;

import com.example.microserviceclasses.dto.ClassDTO;
import com.example.microserviceclasses.dto.ParentClassDTO;
import com.example.microserviceclasses.entity.ClassEntity;
import com.example.microserviceclasses.repository.ClassRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ClassService {

    private final ClassRepository classRepository;

    public ClassService(ClassRepository classRepository) {
        this.classRepository = classRepository;
    }

    public List<ParentClassDTO> getNestedClasses() {
        List<ClassEntity> entities = classRepository.findAll();

        // Map for parents
        Map<Long, ParentClassDTO> parentMap = new HashMap<>();
        // Map for children
        Map<Long, ClassDTO> childMap = new HashMap<>();

        for (ClassEntity e : entities) {
            if (e.getParentId() == 0) {
                parentMap.put(e.getId(), new ParentClassDTO(e.getName()));
            } else {
                childMap.put(e.getId(), new ClassDTO(e.getName()));
            }
        }

        // Attach only one level children
        for (ClassEntity e : entities) {
            if (e.getParentId() != 0) {
                ParentClassDTO parent = parentMap.get(e.getParentId());
                if (parent != null) {
                    parent.getSubClasses().add(childMap.get(e.getId()));
                }
            }
        }

        return new ArrayList<>(parentMap.values());
    }

    public ClassEntity getById(Long id) {
        return classRepository.findById(id).orElse(null);
    }

    public ClassEntity save(ClassEntity entity) {
        return classRepository.save(entity);
    }
}
