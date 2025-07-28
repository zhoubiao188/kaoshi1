package com.example.sms.service;

import com.example.sms.entity.Student;
import com.example.sms.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public Student login(String studentNo, String password) {
        Student student = studentRepository.findByStudentNo(studentNo);
        if (student != null && student.getPassword().equals(password)) {
            return student;
        }
        return null;
    }
} 