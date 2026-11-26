package com.sch.studentcollaborationhub.service;

import com.sch.studentcollaborationhub.model.Student;
import com.sch.studentcollaborationhub.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student registerStudent(Student student) {
        return studentRepository.save(student);
    }
}