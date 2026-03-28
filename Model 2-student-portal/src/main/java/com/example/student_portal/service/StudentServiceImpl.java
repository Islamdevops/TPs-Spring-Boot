package com.example.student_portal.service;

import com.example.student_portal.model.Student;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class StudentServiceImpl implements StudentService {

    private final Map<Long, Student> studentDb = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong();

    public StudentServiceImpl() {

        studentDb.put(1L, new Student(1L,"John Doe",21,"john@example.com","CS","CS123456"));
        studentDb.put(2L, new Student(2L,"Jane Smith",22,"jane@example.com","Math","MT789012"));
        studentDb.put(3L, new Student(3L,"Bob Johnson",20,"bob@example.com","Physics","PH345678"));
        idCounter.set(3);
    }

    @Override
    public List<Student> getAllStudents() {
        return new ArrayList<>(studentDb.values());
    }

    @Override
    public Optional<Student> getStudentById(Long id) {
        return Optional.ofNullable(studentDb.get(id));
    }

    @Override
    public Student saveStudent(Student student) {
        if (student.getId() == null) student.setId(idCounter.incrementAndGet());
        studentDb.put(student.getId(), student);
        return student;
    }

    @Override
    public void deleteStudent(Long id) {
        studentDb.remove(id);
    }
}