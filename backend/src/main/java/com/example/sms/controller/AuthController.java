package com.example.sms.controller;

import com.example.sms.entity.Student;
import com.example.sms.entity.Teacher;
import com.example.sms.repository.StudentRepository;
import com.example.sms.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private TeacherRepository teacherRepository;

    @PostMapping("/student")
    public Student studentLogin(@RequestParam String studentNo, @RequestParam String password) {
        Student student = studentRepository.findByStudentNo(studentNo);
        if (student != null && student.getPassword().equals(password)) {
            student.setPassword(null);
            return student;
        }
        return null;
    }

    @PostMapping("/teacher")
    public Teacher teacherLogin(@RequestParam String username, @RequestParam String password) {
        Teacher teacher = teacherRepository.findByUsername(username);
        if (teacher != null && teacher.getPassword().equals(password)) {
            teacher.setPassword(null);
            return teacher;
        }
        return null;
    }
} 