package com.example.microserviceclasses.dto;

import java.util.ArrayList;
import java.util.List;

public class ParentClassDTO {
    private String name;
    private List<ClassDTO> subClasses = new ArrayList<>();

    public ParentClassDTO(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public List<ClassDTO> getSubClasses() { return subClasses; }
}
