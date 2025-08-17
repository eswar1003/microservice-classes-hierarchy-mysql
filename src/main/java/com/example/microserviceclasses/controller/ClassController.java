package com.example.microserviceclasses.controller;

import com.example.microserviceclasses.annotation.LogMethodParam;
import com.example.microserviceclasses.dto.ClassDTO;
import com.example.microserviceclasses.dto.ParentClassDTO;
import com.example.microserviceclasses.entity.ClassEntity;
import com.example.microserviceclasses.service.ClassService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
public class ClassController {

    private final ClassService classService;

    public ClassController(ClassService classService) {
        this.classService = classService;
    }

    @PostMapping
    @LogMethodParam
    public ClassEntity addClass(@RequestBody ClassEntity entity) {
        return classService.save(entity);
    }

    @GetMapping("/{id}")
    public ClassEntity getById(@PathVariable Long id) {
        return classService.getById(id);
    }

    @GetMapping("/nested")
    public List<ParentClassDTO> getNestedClasses() {
        return classService.getNestedClasses();
    }
}
