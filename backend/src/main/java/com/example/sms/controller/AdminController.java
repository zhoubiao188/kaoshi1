package com.example.sms.controller;

import com.example.sms.entity.Admin;
import com.example.sms.entity.Teacher;
import com.example.sms.repository.AdminRepository;
import com.example.sms.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private AdminRepository adminRepository;
    @Autowired
    private TeacherRepository teacherRepository;

    @PostMapping("/login")
    public Admin login(@RequestParam String username, @RequestParam String password) {
        Admin admin = adminRepository.findByUsername(username);
        if (admin != null && admin.getPassword().equals(password)) {
            admin.setPassword(null);
            return admin;
        }
        return null;
    }

    @PostMapping("/addTeacher")
    public Teacher addTeacher(@RequestBody Teacher teacher) {
        return teacherRepository.save(teacher);
    }
} 