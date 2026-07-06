package com.example.courseapi.repository;

import com.example.courseapi.model.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InstructorRepository {

    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "a@example.com"));
        instructors.add(new Instructor(2L, "Tran Thi B", "b@example.com"));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Instructor findById(Long id) {
        for (Instructor i : instructors) {
            if (i.getId().equals(id)) {
                return i;
            }
        }
        return null;
    }
}